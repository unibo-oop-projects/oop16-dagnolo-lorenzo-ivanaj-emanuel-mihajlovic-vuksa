package hotelmaster.hotelstructure;

import java.util.Set;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * A room identified by an ID, a certain type of room and its extras (if there
 * are any).
 */
public interface Room {
    /**
     * Returns the ID of the room.
     * 
     * @return the ID
     */
    RoomID getID();

    /**
     * Returns the type of the room.
     * 
     * @return the type
     */
    RoomTypePriceDescriber getType();

    /**
     * Returns the extras associated with the room.
     * 
     * @return the extras
     */
    Set<RoomExtraPriceDescriber> getExtras();

    /**
     * Returns the occupations of this room.
     * 
     * @return the occupations
     */
    Set<Occupation> getTimeTable();
}
