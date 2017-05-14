package hotelmaster.structure;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import com.google.common.collect.TreeMultimap;

import hotelmaster.pricing.PriceDescriber;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.ModifiableStay;
import hotelmaster.reservations.Stay;
import hotelmaster.utility.collections.CollectionOperation;
import hotelmaster.utility.collections.TriggeringSet;
import hotelmaster.utility.collections.TypeSetMap;

/**
 * The implementation of Hotel.
 */
public class HotelImpl implements ModifiableHotel {

    private final TypeSetMap<PriceDescriber> priceDescribers;
    private final Map<Integer, AtomicInteger> floors;
    private final TriggeringSet<ModifiableRoom> rooms;
    private final Set<Client> clients;
    private final Set<ModifiableStay> stays;
    private final TreeMultimap<Integer, Integer> floorGaps;
    private boolean floorGapsValid;

    HotelImpl() {
        this.priceDescribers = TypeSetMap.create();
        this.floors = new HashMap<>();
        this.rooms = new TriggeringSet<>();
        this.clients = new TreeSet<>();
        this.stays = new TreeSet<>();
        this.floorGaps = TreeMultimap.create();
        floorGapsValid = false;
        final Runnable invalidate = () -> floorGapsValid = false;
        this.rooms.addTrigger(invalidate, CollectionOperation.REMOVE);
        this.rooms.addTrigger(invalidate, CollectionOperation.ADD);
    }

    @Override
    public boolean addClient(final Client client) {
        return clients.add(client);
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
    public Set<Room> getRoomView() {
        return Collections.unmodifiableSet(this.rooms);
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
    public HotelManager getHotelManager() {
        return new HotelManagerImpl();
    }

    @Override
    public int addFloor() {
        this.floors.put(this.floors.size() + 1, new AtomicInteger());
        return this.floors.size();
    }

    @Override
    public int removeFloor() {
        this.floors.remove(Collections.max(this.floors.keySet()));
        return this.floors.size();
    }

    @Override
    public Map<Integer, AtomicInteger> roomsOnFloors() {
        return this.floors;
    }

    @Override
    public Set<Integer> getFloorHoles(final int floor) {
        if (!this.floorGapsValid) {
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
            floorGapsValid = true;
        }
        return floorGaps.get(floor);
    }

    @Override
    public <T extends PriceDescriber> Set<T> getPricesOf(final Class<T> priceType) {
        return priceDescribers.get(priceType);
    }

    @Override
    public Set<ModifiableRoom> getRooms() {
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

}
