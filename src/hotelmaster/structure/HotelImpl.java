package hotelmaster.structure;

import java.time.LocalTime;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Ordering;
import com.google.common.collect.TreeMultimap;

import hotelmaster.pricing.PriceDescriber;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.ModifiableStay;
import hotelmaster.reservations.Stay;
import hotelmaster.reservations.StayCleanup;
import hotelmaster.utility.collections.TriggeringOperation;
import hotelmaster.utility.collections.TriggeringNoDupsList;
import hotelmaster.utility.collections.TypeSetMap;

/**
 * The implementation of Hotel.
 */
public class HotelImpl implements ModifiableHotel {

    private final TypeSetMap<PriceDescriber> priceDescribers;
    private final Map<Integer, AtomicInteger> floors;
    private final List<ModifiableRoom> rooms;
    private final Set<Client> clients;
    private final Set<ModifiableStay> stays;
    private final TreeMultimap<Integer, Integer> floorGaps;
    private StayCleanup stayCleanup;
    private static final ModifiableHotel SINGLETON = new HotelImpl();

    HotelImpl() {
        this.priceDescribers = TypeSetMap.create();
        this.floors = new TreeMap<>();
        this.clients = new TreeSet<>();
        // Since the StayCleanup object relies on a thread in order to remove
        // old stays, the structure needs to be synchronized
        this.stays = Collections.synchronizedSet(new TreeSet<>());
        this.floorGaps = TreeMultimap.create(Ordering.natural(), Ordering.natural());
        this.rooms = new TriggeringNoDupsList<>();
        ((TriggeringNoDupsList<ModifiableRoom>) this.rooms).addConsumer(TriggeringOperation.REMOVE,
                new Consumer<ModifiableRoom>() {
                    // Adds the removed room to the gaps, if it was between
                    // rooms (if it
                    // is the last room on the floor, there is no gap when it
                    // gets
                    // removed)

                    private final TreeMultimap<Integer, Integer> innerFloorGaps = floorGaps;

                    @Override
                    public void accept(final ModifiableRoom t) {
                        /* 
                         * 1. Finds the room "A" on t's floor with the highest number-on-floor
                         * 2. Checks if t's number-on-floor is A's number-on-floor
                         * 3. Adds the gap if A and t are not the same
                         * */
                        final Optional<ModifiableRoom> highestRoom = rooms.stream()
                                .filter(room -> room.getID().getFloor() == t.getID().getFloor())
                                .max((room1, room2) -> room1.compareTo(room2));
                        if (highestRoom.isPresent() && highestRoom.get().equals(t)) {
                            innerFloorGaps.get(t.getID().getFloor()).add(t.getID().getNumberOnFloor());
                        }
                    }

                });
        ((TriggeringNoDupsList<ModifiableRoom>) this.rooms).addConsumer(TriggeringOperation.ADD,
                new Consumer<ModifiableRoom>() {
                    // Removes the added room from the gaps, if it was between
                    // rooms

                    private final TreeMultimap<Integer, Integer> innerFloorGaps = floorGaps;

                    @Override
                    public void accept(final ModifiableRoom t) {
                        innerFloorGaps.get(t.getID().getFloor()).remove(t.getID().getNumberOnFloor());
                    }

                });
    }

    @Override
    public Map<Integer, AtomicInteger> getFloorView() {
        return Collections.unmodifiableMap(this.floors);
    }

    @Override
    public <T extends PriceDescriber> Set<T> getPriceView(final Class<T> priceType) {
        return Collections.unmodifiableSet(this.priceDescribers.get(priceType));
    }

    @Override
    public <T extends PriceDescriber> boolean hasPriceDescriber(final T price) {
        return this.priceDescribers.contains(price);
    }

    @Override
    public List<Room> getRoomView() {
        return Collections.unmodifiableList(this.rooms);
    }

    @Override
    public Set<Stay> getStayView() {
        return Collections.unmodifiableSet(this.stays);
    }

    @Override
    public Set<Client> getClientView() {
        return Collections.unmodifiableSet(this.clients);
    }

    @Override
    public int addFloor() {
        this.floors.put(this.floors.size() + 1, new AtomicInteger());
        return this.floors.size();
    }

    @Override
    public int removeFloor() {
        final int floorToRemove = Collections.max(this.floors.keySet());
        this.floors.remove(floorToRemove);
        return this.floors.size();
    }

    @Override
    public Map<Integer, AtomicInteger> roomsOnFloors() {
        return this.floors;
    }

    @Override
    public Iterator<Integer> getFloorGaps(final int floor) {
        /*
         * This function checks if the floor gaps are still valid. If an
         * add/remove has happened, it re-checks the gaps.
         */
        /*
        if (!this.floorGapsValid.get(floor)) {
            floorGaps.removeAll(floor);
            final List<Room> roomsOnFloor = this.rooms.stream().filter(room -> room.getID().getFloor() == floor)
                    .collect(Collectors.toList());
            int previousValue = rooms.iterator().next().getID().getNumberOnFloor();
            for (final Room room : roomsOnFloor) {
                previousValue++;
                while (previousValue < room.getID().getNumberOnFloor()) {
                    floorGaps.get(floor).add(previousValue);
                    previousValue++;
                }
                previousValue = room.getID().getNumberOnFloor();
            }
            floorGapsValid.put(floor, true);
        }
        */
        return ImmutableSet.copyOf(floorGaps.get(floor)).iterator();
    }

    @Override
    public <T extends PriceDescriber> Set<T> getPricesOf(final Class<T> priceType) {
        return priceDescribers.get(priceType);
    }

    @Override
    public List<ModifiableRoom> getRooms() {
        return this.rooms;
    }

    @Override
    public Set<ModifiableStay> getStays() {
        return this.stays;
    }

    @Override
    public Set<Client> getClients() {
        return this.clients;
    }

    @Override
    public void activateStayCleanupTimer(final LocalTime callTime) {
        if (this.stayCleanup != null) {
            this.stayCleanup.abort();
        }
        this.stayCleanup = StayCleanup.create(callTime);
    }

    /**
     * Returns the singleton instance of Hotel.
     * 
     * @return the singleton
     */
    protected static ModifiableHotel instance() {
        return SINGLETON;
    }

}
