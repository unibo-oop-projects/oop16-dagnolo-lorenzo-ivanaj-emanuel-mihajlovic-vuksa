package hotelmaster.structure;

import java.time.LocalTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Ordering;
import com.google.common.collect.TreeMultimap;

import hotelmaster.database.factory.DataFactory;
import hotelmaster.database.factory.DatabaseFactory;
import hotelmaster.database.utilities.DocumentUtilities;
import hotelmaster.pricing.PriceCollection;
import hotelmaster.pricing.PriceDescriber;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.DocumentType;
import hotelmaster.reservations.Stay;
import hotelmaster.reservations.StayCleanup;
import hotelmaster.reservations.StayCollection;
import hotelmaster.utility.collections.Trigger;
import hotelmaster.utility.collections.TriggeringOperation;

/**
 * The implementation of Hotel.
 */
public class HotelImpl implements ModifiableHotel {

    private PriceCollection prices;
    private RoomCollection rooms;
    private StayCollection stays;
    private Set<DocumentType> documents;

    private StayCleanup stayCleanup;
    private final Map<Integer, Integer> floors;
    private final TreeMultimap<Integer, Integer> floorGaps;

    private DataFactory data;

    static class SingletonHolder {
        private static final HotelImpl SINGLETON = new HotelImpl();
    }

    HotelImpl() {
        this.floors = new HashMap<>();
        this.floorGaps = TreeMultimap.create(Ordering.natural(), Ordering.natural());
    }

    private void loadData() {
        this.prices = PriceCollection.create();
        this.rooms = RoomCollection.create();
        this.stays = StayCollection.create();
        this.documents = new HashSet<>(new DocumentUtilities().getAll());
        this.triggerBinding();
    }

    private void triggerBinding() {
        this.rooms.addTrigger(Trigger.create(TriggeringOperation.REMOVE, new AddGaps()));
        this.rooms.addTrigger(Trigger.create(TriggeringOperation.ADD, new RemoveGaps()));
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
        return Collections.unmodifiableSet(this.prices.get(priceType));
    }

    @Override
    public <T extends PriceDescriber> boolean hasPriceDescriber(final T price) {
        return this.prices.contains(price);
    }

    @Override
    public Set<Room> getRoomView() {
        return ImmutableSet.copyOf(this.rooms);
    }

    @Override
    public Set<Stay> getStayView() {
        return ImmutableSet.copyOf(this.stays);
    }

    @Override
    public Set<Client> getClientView() {
        return this.stays.stream().map(stay -> stay.getClient()).collect(Collectors.toSet());
    }

    @Override
    public int addFloors(final int amount) {
        int toAdd = amount;
        while (toAdd > 0) {
            this.floors.put(this.floors.size(), 0);
            toAdd--;
        }
        return this.floors.size();
    }

    @Override
    public int removeFloor(final int floorToRemove) {
        this.floors.remove(floorToRemove);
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
    public PriceCollection getPriceManager() {
        return this.prices;
    }

    @Override
    public RoomCollection getRooms() {
        return this.rooms;
    }

    @Override
    public StayCollection getStays() {
        return this.stays;
    }

    @Override
    public void activateStayCleanupTimer(final LocalTime callTime) {
        if (this.stayCleanup != null) {
            this.stayCleanup.abort();
        }
        this.stayCleanup = StayCleanup.create(callTime);
    }

    @Override
    public DataFactory getData() {
        return this.data;
    }

    @Override
    public void setDataSource(final DataFactory data) throws IllegalStateException {
        if (this.data != null) {
            throw new IllegalStateException("Data source is already set");
        }
        this.data = data;
        this.loadData();
    }

    /**
     * Returns the singleton instance of Hotel.
     * 
     * @return the singleton
     */
    protected static ModifiableHotel instance() {
        if (SingletonHolder.SINGLETON.data == null) {
            SingletonHolder.SINGLETON.setDataSource(new DatabaseFactory());
        }
        return SingletonHolder.SINGLETON;
    }

    private Optional<Room> highestRoomOnFloor(final int floor) {
        if (floor < 0) {
            throw new IllegalArgumentException("Floor cannot be negative");
        }
        if (this.rooms.stream().mapToInt(room -> room.getID().getFloor()).distinct().max().orElseGet(() -> 0) < floor) {
            return Optional.empty();
        }
        return rooms.stream().filter(room -> room.getID().getFloor() == floor)
                .max((room1, room2) -> room1.compareTo(room2));
    }

    private class AddGaps implements Consumer<Room> {
        /*
         * Adds a room to the gaps, if it was between rooms (if it
         * is the last room on the floor, there is no gap when it gets
         * removed)
         */
        private final TreeMultimap<Integer, Integer> innerFloorGaps = floorGaps;

        @Override
        public void accept(final Room t) {
            /*
             * 1. Finds the room "A" on t's floor with the highest
             * number-on-floor 2. Checks if t's number-on-floor is A's
             * number-on-floor 3. Adds the gap if A and t are not the same
             */
            final Optional<Room> highestRoom = highestRoomOnFloor(t.getID().getFloor());
            if (highestRoom.isPresent()
                    && highestRoom.get().getID().getNumberOnFloor() < t.getID().getNumberOnFloor()) {
                innerFloorGaps.get(t.getID().getFloor()).add(t.getID().getNumberOnFloor());
                floors.put(t.getID().getFloor(), highestRoom.get().getID().getNumberOnFloor());
            } else {
                floors.put(t.getID().getFloor(), 0);
            }
        }
    }

    private class RemoveGaps implements Consumer<Room> {
        /* Removes the room from the gaps, if it was between rooms */

        private final TreeMultimap<Integer, Integer> innerFloorGaps = floorGaps;

        @Override
        public void accept(final Room t) {
            innerFloorGaps.get(t.getID().getFloor()).remove(t.getID().getNumberOnFloor());
            final Optional<Room> highestRoom = highestRoomOnFloor(t.getID().getFloor());
            if (highestRoom.isPresent() && highestRoom.get().equals(t)) {
                floors.put(t.getID().getFloor(), t.getID().getNumberOnFloor());
            }
        }
    }
}
