package hotelmaster.structure;

import java.util.Set;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.reservations.Occupation;

/**
 * A room identified by an ID. Contains its type, extras and currently reserved
 * stays through a set of Occupations.
 */
public interface Room extends Comparable<Room> {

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
