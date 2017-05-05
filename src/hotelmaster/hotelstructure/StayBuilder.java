package hotelmaster.hotelstructure;

import java.util.Map;

import hotelmaster.exceptions.PriceDescriberException;
import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.utility.time.FixedPeriod;

/**
 * Manages the creation of a stay through 2 steps. In the first step, the
 * client's information and the stay's duration are registerd. In the second
 * step, the rooms are added to the stay. After adding at least 1 room to the
 * stay, it may be finalized through the "complete" function. Once finalized,
 * the instance throws an exception for any method called upon it.
 */
public interface StayBuilder {

    /**
     * Adds a room to this stay. Must set the start and end dates and the
     * parameters related to the client before calling. Once this function is
     * successfully called, the parameters that have been previously set are
     * locked. Only "build" and this function can be called from then on.
     * 
     * @param room
     *            the room to be added
     * @param people
     *            the people in the room
     * @return this StayBuilder instance
     * @throws PriceDescriberException
     *             a given PersonPriceDescriber does not exist in the hotel
     * @throws IllegalStateException
     *             the dates or client-related parameters have not been all set
     */
    StayBuilder addRoom(Room room, Map<PersonPriceDescriber, Integer> people)
            throws PriceDescriberException, IllegalStateException;

    /**
     * Sets the client of this Stay.
     * 
     * @param client
     *            the client to be set
     * @return this StayBuilder instance
     * @throws IllegalStateException
     *             the StayBuilder is already past step 1
     */
    StayBuilder setClient(Client client) throws IllegalStateException;

    /**
     * Sets the dates of this Stay.
     * 
     * @param dates
     *            the dates to be set
     * @return this StayBuilder instance
     * @throws IllegalStateException
     *             the StayBuilder is already past step 1
     */
    StayBuilder setDates(FixedPeriod dates) throws IllegalStateException;

    /**
     * Sets the type of this Stay.
     * 
     * @param stayType
     *            the stay type to be set.
     * @return this StayBuilder instance
     * @throws PriceDescriberException
     *             the price describer does not exist in the hotel
     * @throws IllegalStateException
     *             the StayBuilder is already past step 1
     */
    StayBuilder setType(StayTypePriceDescriber stayType) throws PriceDescriberException, IllegalStateException;

    /**
     * Adds a stay extra to the already added extras.
     * 
     * @param stayExtra
     *            the extra to be added
     * @return this StayBuilder instance
     * @throws PriceDescriberException
     *             the price describer does not exist in the hotel
     * @throws IllegalStateException
     *             the StayBuilder is already past step 1
     */
    StayBuilder addExtra(StayExtraPriceDescriber stayExtra) throws PriceDescriberException, IllegalStateException;

    /**
     * Completes the StayBuilder, disabling further function calls and writing
     * the stay to the hotel.
     * 
     * @throws IllegalStateException
     *             the functions haven't been properly called
     */
    void complete() throws IllegalStateException;

    /**
     * Returns an instanced StayBuilder for the given Hotel.
     * 
     * @param hotel
     *            the hotel
     * @return the StayBuilder instance
     */
    static StayBuilder forHotel(Hotel hotel) {
        // TODO: return an implementation of Reservation
        return null;
    }
}
