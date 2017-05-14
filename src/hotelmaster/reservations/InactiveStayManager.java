package hotelmaster.reservations;

import java.time.LocalDate;

import hotelmaster.exceptions.OccupiedRoomException;
import hotelmaster.structure.Room;

/**
 * A stay manager which allows modifying an inactive stay's state and
 * parameters.
 */
public interface InactiveStayManager extends StayManager {

    /**
     * Activates the stay. If the beginning date is not today's date, it is set
     * to today's date. This operation invalidates this object, since the stay
     * becomes active.
     * 
     * @throws IllegalStateException
     *             the stay relevant to this StayManager is no longer inactive
     */
    void checkin() throws IllegalStateException;

    /**
     * Cancels the stay, removing all its relations to the hotel.
     * 
     * @throws IllegalStateException
     *             the stay relevant to this StayManager is no longer inactive
     */
    void cancel() throws IllegalStateException;

    /**
     * Modifies the end date of a stay. If delayed, there must be no conflicts
     * with already-existing stays for rooms.
     * 
     * @param beginningDate
     *            the new beginning-date for the stay
     * @throws IllegalArgumentException
     *             the date is before LocalDate.now()
     * @throws OccupiedRoomException
     *             one or more rooms are occupied by another stay in the period
     *             of time between the old end date and the new end date of this
     *             stay
     * @throws IllegalStateException
     *             the stay relevant to this StayManager is no longer inactive
     */
    void setBeginning(LocalDate beginningDate)
            throws IllegalArgumentException, OccupiedRoomException, IllegalStateException;

    /**
     * Adds a room to the stay's rooms.
     * 
     * @param room
     *            the room to be added
     * @return whether the room has been added or not
     * @throws IllegalArgumentException
     *             the room is not in the hotel
     * @throws OccupiedRoomException
     *             the room is occupied during the stay's dates
     * @throws IllegalStateException
     *             the stay relevant to this StayManager is no longer inactive
     */
    boolean addRoom(Room room) throws IllegalArgumentException, OccupiedRoomException, IllegalStateException;
}
