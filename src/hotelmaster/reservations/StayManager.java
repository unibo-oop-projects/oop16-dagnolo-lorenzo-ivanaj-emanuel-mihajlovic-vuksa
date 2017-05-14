package hotelmaster.reservations;

import java.time.LocalDate;

import hotelmaster.exceptions.OccupiedRoomException;

/**
 * The base stay manager, only allowing the alteration of the end-date.
 */
public interface StayManager {

    /**
     * Modifies the end date of a stay. If delayed, there must be no conflicts
     * with already-existing stays for rooms.
     * 
     * @param endDate
     *            the new end-date for the stay
     * @throws IllegalArgumentException
     *             the date is before LocalDate.now()
     * @throws OccupiedRoomException
     *             one or more rooms are occupied by another stay in the period
     *             of time between the old end date and the new end date of this
     *             stay
     */
    void setEnd(LocalDate endDate) throws IllegalArgumentException, OccupiedRoomException;
}
