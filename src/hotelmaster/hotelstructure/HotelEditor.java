package hotelmaster.hotelstructure;

import hotelmaster.exceptions.ConflictingStayException;
import hotelmaster.exceptions.PriceDescriberException;
import hotelmaster.pricing.PriceDescriber;

/**
 * Allows adding/removing rooms, floors and prices from a hotel.
 */
public interface HotelEditor {

    /**
     * Adds a price describer, if it doesn't already exist.
     * 
     * @param priceDescriber
     *            the PriceDescriber to be added
     * @throws PriceDescriberException
     *             a price describer with the same description and type already
     *             exists in the hotel
     */
    void addPriceDescriber(PriceDescriber priceDescriber) throws PriceDescriberException;

    /**
     * Removes a price describer from the hotel.
     * 
     * @param priceDescriber
     *            the priceDescriber already present in the hotel
     * @throws PriceDescriberException
     *             the priceDescriber doesn't exist in the hotel
     */
    void removePriceDescriber(PriceDescriber priceDescriber) throws PriceDescriberException;

    /**
     * Adds a top floor to the hotel.
     * 
     * @return the number of the added floor
     */
    int addFloor();

    /**
     * Removes the top floor from the hotel. This operation can fail if there is
     * no top floor, or if a room in the top floor is associated with a stay.
     * 
     * @return the number of the removed floor
     * @throws IllegalStateException
     *             the hotel has no floors
     */
    int removeFloor() throws IllegalStateException;

    /**
     * Adds an amount of rooms to a floor. All of the rooms will be instanced
     * such as roomTemplate, but with appropriate an RoomID for each room.
     * 
     * @param floor
     *            the floor on which to add rooms
     * @param amount
     *            the amount of rooms to add
     * @param template
     *            the template room
     * @throws ConflictingStayException
     *             the template isn't finalized, the floor doesn't exist or the
     *             amount value is less than 1
     */
    void addRooms(int floor, int amount, RoomTemplate template) throws ConflictingStayException;

    /**
     * Returns a blank RoomTemplate linked to this hotel's room extras and
     * types.
     * 
     * @return the blank RoomTemplate
     */
    RoomTemplate getBlankRoomTemplate();

    /**
     * Returns the Hotel instance built from this HotelEditor.
     * 
     * @return the Hotel
     */
    Hotel getHotel();

    /**
     * Returns a HotelEditor for a blank hotel.
     * 
     * @return the HotelEditor
     */
    static HotelEditor fromBlank() {
        // TODO: return an implementation of HotelEditor
        return null;
    }

    /**
     * Returns a HotelEditor for an already existing hotel.
     * 
     * @param hotel
     *            the hotel from which to create a HotelEditor
     * @return the HotelEditor
     */
    static HotelEditor fromExisting(Hotel hotel) {
        // TODO: return an implementation of HotelEditor
        return null;
    }
}
