package hotelmaster.structure;

import java.util.Set;

import hotelmaster.pricing.PriceDescriber;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.Stay;
import hotelmaster.reservations.StayBuilder;
import hotelmaster.reservations.StayManager;

/**
 * The hotel containing all of its {@link PriceDescriber}s, {@link Room}s and {@link Stay}s.
 */
public interface Hotel {

    /**
     * Returns the amount of floors in the hotel (counting from 0).
     * 
     * @return the amount of floors
     */
    int getFloors();

    /**
     * Returns the PriceDescribers of a certain given type. This Set may not be
     * modified.
     * 
     * @param <T>
     *            the type of the price describer
     * @param priceType
     *            the type of the price describers to be returned
     * @return the PriceDescribers in an unmodifiable set
     */
    <T extends PriceDescriber> Set<T> getPriceView(Class<T> priceType);

    /**
     * Returns whether this hotel has a given PriceDescriber.
     * 
     * @param <T>
     *            the type of the price describer
     * @param price
     *            the PriceDescriber
     * @return the existence of the PriceDescriber
     */
    <T extends PriceDescriber> boolean hasPriceDescriber(T price);

    /**
     * Returns all the rooms in the hotel. This Set may not be modified.
     * 
     * @return the unmodifiable set of rooms
     */
    Set<Room> getRoomView();

    /**
     * Returns all the stays in the hotel. This Set may not be modified.
     * 
     * @return the unmodifiable set of stays
     */
    Set<Stay> getStayView();

    /**
     * Returns all the clients which are or have been in the hotel. This Set may
     * not be modified.
     * 
     * @return the unmodifiable set of clients
     */
    Set<Client> getClientView();

    /**
     * Returns a new StayBuilder instance associated with this hotel.
     * 
     * @return the StayBuilder
     */
    StayBuilder getStayBuilder();

    /**
     * Returns the {@link StayManager} associated with this hotel and the given stay.
     * 
     * @param stay
     *            the stay to be modified
     * @return the StayManager
     * @throws IllegalArgumentException
     *             the stay does not exist in the hotel
     */
    StayManager getStayManager(Stay stay) throws IllegalArgumentException;

    /**
     * Instances an empty Hotel.
     * 
     * @return the new Hotel instance
     */
    static Hotel create() {
        // TODO: return a blank hotel instance
        return null;
    }
}
