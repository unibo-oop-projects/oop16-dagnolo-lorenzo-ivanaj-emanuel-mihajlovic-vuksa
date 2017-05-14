package hotelmaster.structure;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.reservations.Occupation;

/**
 * A room whose occupations can be modified according to certain rules.
 */
public interface ModifiableRoom extends Room {

    /**
     * Adds an occupation to the set of occupations in the Room, if there are no
     * conflicts with the Stays' dates.
     * 
     * @param occ
     *            the occupation
     * @return whether the operation failed or succeeded
     */
    boolean addOccupation(Occupation occ);

    /**
     * Removes an occupation from the set of occupations in the Room, if the
     * occupation exists.
     * 
     * @param occ
     *            the occupation
     * @return whether the operation failed or succeeded
     */
    boolean removeOccupation(Occupation occ);

    /**
     * Sets the type of the room.
     * 
     * @param type
     *            the new type. It must exist in the room's hotel
     */
    void setType(RoomTypePriceDescriber type);

    /**
     * Adds an extra to the room.
     * 
     * @param extra
     *            the extra to be added. It must exist in the room's hotel and
     *            not be already present in the room's extras
     * @return whether the operation failed or succeeded
     */
    boolean addExtra(RoomExtraPriceDescriber extra);

    /**
     * Removes an extra from the room.
     * 
     * @param extra
     *            the extra to be removed
     * @return whether the operation failed or succeeded
     */
    boolean removeExtra(RoomExtraPriceDescriber extra);

    /**
     * Returns a new instance of room, with the ID set to the appropriate floor
     * and number-on-floor.
     * 
     * @param floor
     *            the floor on which the room is
     * @param numberOnFloor
     *            the number of the room on its floor
     * @return the instance
     */
    static ModifiableRoom blank(final int floor, final int numberOnFloor) {
        return new RoomImpl(floor, numberOnFloor);
    }
}
