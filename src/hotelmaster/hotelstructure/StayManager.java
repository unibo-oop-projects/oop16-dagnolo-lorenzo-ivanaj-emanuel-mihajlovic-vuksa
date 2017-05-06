package hotelmaster.hotelstructure;

import java.time.LocalDate;

import hotelmaster.exceptions.OccupiedRoomException;

/**
 * Allows the management of one single stay.
 */
public interface StayManager {

    /**
     * Concludes the stay, removing it from the hotel and returning its total
     * cost.
     * 
     * @return the cost of the removed stay
     */
    double checkout();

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
    void modifyEnd(LocalDate endDate) throws IllegalArgumentException, OccupiedRoomException;
}
