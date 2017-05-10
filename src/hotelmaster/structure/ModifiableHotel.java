package hotelmaster.structure;

import java.util.Set;

import hotelmaster.pricing.PriceDescriber;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.Stay;

/**
 * A modifiable Hotel. All fields are modifiable through setters.
 */
public interface ModifiableHotel extends Hotel {
    /**
     * Adds a floor to the hotel.
     * 
     * @return the amount of floors in the hotel
     */
    int addFloor();

    /**
     * Removes a floor from the hotel.
     * 
     * @return the amount of floors in the hotel
     */
    int removeFloor();

    /**
     * Returns a modifiable set of the prices of the given type.
     * 
     * @param <T>
     *            the type of prices to retrieve
     * @param priceType
     *            the type of prices to retrieve
     * @return the set of prices
     */
    <T extends PriceDescriber> Set<T> getPricesOf(Class<T> priceType);

    /**
     * Returns a modifiable set of all the rooms in the hotel.
     * 
     * @return the set of rooms
     */
    Set<Room> getRooms();

    /**
     * Returns a modifiable set of all the stays in the hotel.
     * 
     * @return the set of stays
     */
    Set<Stay> getStays();

    /**
     * Returns a modifiable set of all the clients in the hotel.
     * 
     * @return the set of clients
     */
    Set<Client> getClients();
}
