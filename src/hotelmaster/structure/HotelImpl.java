package hotelmaster.structure;

import java.time.LocalTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Consumer;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Ordering;
import com.google.common.collect.TreeMultimap;

import hotelmaster.pricing.PriceDescriber;
import hotelmaster.pricing.PriceManager;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.DocumentType;
import hotelmaster.reservations.ModifiableStay;
import hotelmaster.reservations.Stay;
import hotelmaster.reservations.StayCleanup;
import hotelmaster.utility.collections.Trigger;
import hotelmaster.utility.collections.TriggeringDistinctList;
import hotelmaster.utility.collections.TriggeringOperation;

/**
 * The implementation of Hotel.
 */
public class HotelImpl implements ModifiableHotel {

    private final PriceManager priceManager;
    private final Map<Integer, Integer> floors;
    private final TriggeringDistinctList<ModifiableRoom> rooms;
    private final Set<Client> clients;
    private final Set<ModifiableStay> stays;
    private final TreeMultimap<Integer, Integer> floorGaps;
    private final Set<DocumentType> documents;
    private StayCleanup stayCleanup;
    private static final ModifiableHotel SINGLETON = new HotelImpl();

    HotelImpl() {
        this.floors = new TreeMap<>();
        this.clients = new TreeSet<>();
        this.documents = new HashSet<>();
        this.priceManager = PriceManager.create();
        /*
         * Since the StayCleanup object relies on a thread in order to remove
         * old stays, the structure needs to be synchronized
         */
        this.stays = Collections.synchronizedSet(new TreeSet<>());
        this.floorGaps = TreeMultimap.create(Ordering.natural(), Ordering.natural());
        this.rooms = new TriggeringDistinctList<ModifiableRoom>();
        /*
         * Triggers for updating the floorGaps multimap when rooms are added and removed
         */
        this.rooms.addTrigger(Trigger.create(TriggeringOperation.REMOVE, new AddGaps()));
        this.rooms.addTrigger(Trigger.create(TriggeringOperation.ADD, new RemoveGaps()));
        this.bindToData();
        this.refreshData();
    }

    @Override
    public Map<Integer, Integer> getFloorView() {
        return Collections.unmodifiableMap(this.floors);
    }

    @Override
    public Set<DocumentType> getDocuments() {
        return ImmutableSet.copyOf(this.documents);
    }

    @Override
    public <T extends PriceDescriber> Set<T> getPriceView(final Class<T> priceType) {
        return Collections.unmodifiableSet(this.priceManager.get(priceType));
    }

    @Override
    public <T extends PriceDescriber> boolean hasPriceDescriber(final T price) {
        return this.priceManager.contains(price);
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
    public int addFloors(final int amount) {
        int toRemove = amount;
        while (toRemove > 0) {
            this.floors.put(this.floors.size() + 1, 0);
            toRemove--;
        }
        return this.floors.size();
    }

    @Override
    public int removeFloors(final int amount) {
        int toRemove = amount;
        while (toRemove > 0) {
            final int floorToRemove = Collections.max(this.floors.keySet());
            this.floors.remove(floorToRemove);
            toRemove--;
        }
        return this.floors.size();
    }

    @Override
    public Map<Integer, Integer> getFloors() {
        return this.floors;
    }

    @Override
    public Iterator<Integer> getFloorGaps(final int floor) {
        return ImmutableSet.copyOf(floorGaps.get(floor)).iterator();
    }

    @Override
    public PriceManager getPriceManager() {
        return this.priceManager;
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

    private void bindToData() {
        // TODO: add triggers to write to the data source
    }

    private void refreshData() {
        // TODO: fetch data from the data source
    }

    /**
     * Returns the singleton instance of Hotel.
     * 
     * @return the singleton
     */
    protected static ModifiableHotel instance() {
        return SINGLETON;
    }

    private Optional<ModifiableRoom> highestRoomOnFloor(final int floor) {
        // TODO: test
        if (this.rooms.stream().mapToInt(room -> room.getID().getFloor()).distinct().count() < floor) {
            return Optional.empty();
        }
        return rooms.stream().filter(room -> room.getID().getFloor() == floor)
                .max((room1, room2) -> room1.compareTo(room2));
    }

    private class AddGaps implements Consumer<ModifiableRoom> {
        /*
         * Adds a room to the gaps, if it was between rooms (if it
         * is the last room on the floor, there is no gap when it gets
         * removed)
         */
        private final TreeMultimap<Integer, Integer> innerFloorGaps = floorGaps;

        @Override
        public void accept(final ModifiableRoom t) {
            /*
             * 1. Finds the room "A" on t's floor with the highest
             * number-on-floor 2. Checks if t's number-on-floor is A's
             * number-on-floor 3. Adds the gap if A and t are not the same
             */
            final Optional<ModifiableRoom> highestRoom = highestRoomOnFloor(t.getID().getFloor());
            if (highestRoom.isPresent()
                    && highestRoom.get().getID().getNumberOnFloor() < t.getID().getNumberOnFloor()) {
                innerFloorGaps.get(t.getID().getFloor()).add(t.getID().getNumberOnFloor());
                floors.put(t.getID().getFloor(), highestRoom.get().getID().getNumberOnFloor());
            } else {
                floors.put(t.getID().getFloor(), 0);
            }
        }

    }

    private class RemoveGaps implements Consumer<ModifiableRoom> {
        /* Removes the room from the gaps, if it was between rooms */

        private final TreeMultimap<Integer, Integer> innerFloorGaps = floorGaps;

        @Override
        public void accept(final ModifiableRoom t) {
            innerFloorGaps.get(t.getID().getFloor()).remove(t.getID().getNumberOnFloor());
            final Optional<ModifiableRoom> highestRoom = highestRoomOnFloor(t.getID().getFloor());
            if (highestRoom.isPresent() && highestRoom.get().equals(t)) {
                floors.put(t.getID().getFloor(), t.getID().getNumberOnFloor());
            }
        }

    }

}
