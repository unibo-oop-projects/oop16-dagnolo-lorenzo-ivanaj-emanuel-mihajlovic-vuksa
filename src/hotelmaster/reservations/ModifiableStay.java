package hotelmaster.reservations;

import java.time.LocalDate;

import hotelmaster.exceptions.OccupiedRoomException;

/**
 * A stay whose end date can be modified.
 */
public interface ModifiableStay extends Stay {
    /**
     * Set a new end date for the stay. The new end date must be after or on
     * today's date, and there must be no overlaps with the reserved rooms'
     * future stays.
     * 
     * @param endDate
     *            the new end date
     * @throws IllegalArgumentException
     *             the new end date is after today's date
     * @throws OccupiedRoomException
     *             the new end date overlaps with another stay's reservation
     */
    void setEndDate(final LocalDate endDate) throws IllegalArgumentException, OccupiedRoomException;
}
