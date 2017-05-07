package hotelmaster.structure;

import java.util.Set;

import hotelmaster.pricing.PriceDescriber;
import hotelmaster.reservations.Stay;
import hotelmaster.reservations.StayBuilder;
import hotelmaster.reservations.StayManager;

/**
 * The hotel containing all of its prices, rooms and stays.
 */
public interface Hotel {

    /**
     * Returns the amount of floors in the hotel (counting from 0).
     * 
     * @return the amount of floors
     */
    int getFloors();

    /**
     * Returns the PriceDescribers of a certain given type.
     * 
     * @param priceType
     *            the type of the price describers to be returned
     * @return the PriceDescribers
     */
    Set<PriceDescriber> getPricesOf(Class<? extends PriceDescriber> priceType);

    /**
     * Returns whether this hotel has a given PriceDescriber.
     * 
     * @param price
     *            the PriceDescriber
     * @return the existence of the PriceDescriber
     * @throws IllegalArgumentException
     *             the hotel does not support the given type of PriceDescriber
     */
    boolean hasPriceDescriber(PriceDescriber price) throws IllegalArgumentException;

    /**
     * Returns all the rooms in the hotel. This is a snapshot of the rooms of
     * when the function is called.
     * 
     * @return the set of rooms
     */
    Set<Room> getRooms();

    /**
     * Returns all the stays in the hotel. This is a snapshot of the stays of
     * when the function is called.
     * 
     * @return the set of stays
     */
    Set<Stay> getStays();

    /**
     * Returns a new StayBuilder instance associated with this hotel.
     * 
     * @return the StayBuilder
     */
    StayBuilder getStayBuilder();

    /**
     * Returns the StayManager associated with this hotel and the given stay.
     * 
     * @param stay
     *            the stay to be modified
     * @return the StayManager
     * @throws IllegalArgumentException
     *             the stay does not exist in the hotel
     */
    StayManager getStayManager(Stay stay) throws IllegalArgumentException;
}
