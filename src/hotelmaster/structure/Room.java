package hotelmaster.structure;

import java.util.Set;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.reservations.Occupation;
import hotelmaster.utility.time.FixedPeriod;

/**
 * A room identified by an ID. Contains its type, extras and currently reserved
 * stays through a set of Occupations. Comparison is done based on the ID.
 */
public interface Room extends Comparable<Room>, HotelEntity {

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
     * @return the extras in a unmodifiable set
     */
    Set<RoomExtraPriceDescriber> getExtrasView();

    /**
     * Returns the occupations of this room.
     * 
     * @return the occupations in a unmodifiable set
     */
    Set<Occupation> getOccupationsView();

    /**
     * Returns whether this room is occupied during the given dates. This method
     * is a commodity method which can be achieved through the
     * getOccupationsView and various stream operations.
     * 
     * @param dates
     *            the dates to check
     * @return the boolean
     */
    boolean isOccupiedOn(FixedPeriod dates);
}
