package hotelmaster.reservations;

import hotelmaster.exceptions.OccupiedRoomException;
import hotelmaster.exceptions.PriceDescriberException;
import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.utility.time.FixedPeriod;

/**
 * A stay whose parameters can be modified if it has not yet begun. If the stay
 * is already active, only the end date may be modified. In that case, all
 * functions (except for setDates in some situations) will throw an
 * IllegalArgumentException.
 */
public interface ModifiableStay extends Stay {

    /**
     * Sets new dates for the stay. The new end date must be after or on today's
     * date, and there must be no overlaps with the reserved rooms' future
     * stays.
     * 
     * @param dates
     *            the new dates
     * @throws IllegalArgumentException
     *             the new end date is after today's date
     * @throws OccupiedRoomException
     *             the new end date overlaps with another stay's reservation
     * @throws IllegalStateException
     *             the stay's beginning date can't be modified because the Stay
     *             has already begun
     */
    void setDates(FixedPeriod dates) throws IllegalArgumentException, OccupiedRoomException, IllegalStateException;

    /**
     * Sets the type of the stay to a new value.
     * 
     * @param type
     *            the new type
     * @throws PriceDescriberException
     *             the given stay type does not exist in the hotel
     * @throws IllegalStateException
     *             the stay has already begun
     */
    void setType(StayTypePriceDescriber type) throws PriceDescriberException, IllegalStateException;

    /**
     * Adds an extra to the stay's extras.
     * 
     * @param extra
     *            the extra
     * @throws PriceDescriberException
     *             the given stay extra does not exist in the hotel
     * @throws IllegalArgumentException
     *             the stay already has the given stay extra
     * @throws IllegalStateException
     *             the stay has already begun
     */
    void addExtra(StayExtraPriceDescriber extra)
            throws PriceDescriberException, IllegalArgumentException, IllegalStateException;

    /**
     * Removes an extra from the stay's extras.
     * 
     * @param extra
     *            the extra
     * @throws PriceDescriberException
     *             the given stay extra does not exist in the hotel
     * @throws IllegalArgumentException
     *             the stay does not have the given extra
     * @throws IllegalStateException
     *             the stay has already begun
     */
    void removeExtra(StayExtraPriceDescriber extra)
            throws PriceDescriberException, IllegalArgumentException, IllegalStateException;

    /**
     * Completely removes the stay and its associated OccupiedRoom instances
     * from the hotel.
     */
    void remove();
}
