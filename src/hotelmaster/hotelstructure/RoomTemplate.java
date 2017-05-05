package hotelmaster.hotelstructure;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * A template room, representing an ID-less room. To be used when adding rooms
 * to a hotel.
 */
public interface RoomTemplate {

    /**
     * Set the type of the room.
     * 
     * @param roomType
     *            the type of the room
     * @return this instance of RoomTemplate
     * @throws IllegalArgumentException
     *             the roomType does not exist in the hotel
     */
    RoomTemplate setRoomType(RoomTypePriceDescriber roomType) throws IllegalArgumentException;

    /**
     * Add an extra to this room.
     * 
     * @param roomExtra
     *            the extra for the room
     * @return this instance of RoomTemplate
     * @throws IllegalArgumentException
     *             the roomExtra does not exist in the hotel
     */
    RoomTemplate addRoomExtra(RoomExtraPriceDescriber roomExtra) throws IllegalArgumentException;
}
