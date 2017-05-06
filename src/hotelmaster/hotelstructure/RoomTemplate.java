package hotelmaster.hotelstructure;

import hotelmaster.exceptions.PriceDescriberException;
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
     * @throws PriceDescriberException
     *             the roomType does not exist in the hotel
     */
    RoomTemplate setRoomType(RoomTypePriceDescriber roomType) throws PriceDescriberException;

    /**
     * Add an extra to this room.
     * 
     * @param roomExtra
     *            the extra for the room
     * @return this instance of RoomTemplate
     * @throws PriceDescriberException
     *             the roomExtra does not exist in the hotel
     * @throws IllegalArgumentException
     *             roomExtra has already been added to the extras
     */
    RoomTemplate addRoomExtra(RoomExtraPriceDescriber roomExtra)
            throws PriceDescriberException, IllegalArgumentException;
}
