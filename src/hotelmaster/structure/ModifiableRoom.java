package hotelmaster.structure;

import hotelmaster.exceptions.OccupiedRoomException;
import hotelmaster.exceptions.PriceDescriberException;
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
     * @throws OccupiedRoomException
     *             some Stays' dates are conflicting
     */
    void addOccupation(Occupation occ) throws OccupiedRoomException;

    /**
     * Removes an occupation from the set of occupations in the Room, if the
     * occupation exists.
     * 
     * @param occ
     *            the occupation
     * @throws IllegalArgumentException
     *             the occupation does not exist
     */
    void removeOccupation(Occupation occ) throws IllegalArgumentException;

    /**
     * Sets the type of the room.
     * 
     * @param type
     *            the new type. It must exist in the room's hotel
     * @throws PriceDescriberException
     *             the type does not exist in the hotel
     */
    void setType(RoomTypePriceDescriber type) throws PriceDescriberException;

    /**
     * Adds an extra to the room.
     * 
     * @param extra
     *            the extra to be added. It must exist in the room's hotel and
     *            not be already present in the room's extras
     * @throws PriceDescriberException
     *             the extra does not exist in the hotel
     * @throws IllegalArgumentException
     *             this room already has the extra
     */
    void addExtra(RoomExtraPriceDescriber extra) throws PriceDescriberException, IllegalArgumentException;

    /**
     * Removes an extra from the room.
     * 
     * @param extra
     *            the extra to be removed
     * @throws IllegalArgumentException
     *             this room does not have the extra
     */
    void removeExtra(RoomExtraPriceDescriber extra) throws IllegalArgumentException;
}
