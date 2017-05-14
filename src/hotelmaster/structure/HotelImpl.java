package hotelmaster.structure;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

import hotelmaster.pricing.PriceDescriber;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.Stay;
import hotelmaster.utility.collections.TypeSetMap;

/**
 * The implementation of Hotel.
 */
public class HotelImpl implements ModifiableHotel {

    private final TypeSetMap<PriceDescriber> priceDescribers;
    private final Map<Integer, AtomicInteger> floors;
    private final Set<Room> rooms;
    private final Set<Client> clients;
    private final Set<Stay> stays;

    HotelImpl() {
        this.priceDescribers = TypeSetMap.create();
        this.floors = new HashMap<>();
        this.rooms = new TreeSet<>();
        this.clients = new TreeSet<>();
        this.stays = new TreeSet<>();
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
        // TODO Auto-generated method stub
        return null;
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
    public <T extends PriceDescriber> Set<T> getPricesOf(final Class<T> priceType) {
        return priceDescribers.get(priceType);
    }

    @Override
    public Set<Room> getRooms() {
        return this.rooms;
    }

    @Override
    public Set<Stay> getStays() {
        return this.stays;
    }

    @Override
    public Set<Client> getClients() {
        return this.clients;
    }

}
