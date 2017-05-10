package hotelmaster.structure;

import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.PriceDescriber;

/**
 * Allows adding/removing rooms, floors and prices from a {@link Hotel}.
 */
public interface HotelManager {

    /**
     * Adds a price describer, if it doesn't already exist.
     * 
     * @param <T>
     *            the type of the PriceDescriber to be added
     * @param priceDescriber
     *            the PriceDescriber to be added
     * @return whether the operation failed or succeeded
     */
    <T extends PriceDescriber> boolean addPriceDescriber(T priceDescriber);

    /**
     * Removes a price describer from the hotel.
     * 
     * @param <T>
     *            the type of the PriceDescriber to be added
     * @param priceDescriber
     *            the priceDescriber already present in the hotel
     * @return whether the operation failed or succeeded
     */
    <T extends PriceDescriber> boolean removePriceDescriber(T priceDescriber);

    /**
     * Adds a top floor to the hotel.
     * 
     * @return the number of the added floor
     */
    int addFloor();

    /**
     * Removes the top floor from the hotel, along with the rooms in it. This
     * operation can fail if there is no top floor, or if a room in the top
     * floor is associated with a stay.
     * 
     * @return the number of floors on the hotel after the removal
     * @throws IllegalStateException
     *             the hotel has no floors
     * @throws RoomRemovalException
     *             the floor has rooms which are associated to a stay in it
     */
    int removeFloor() throws IllegalStateException, RoomRemovalException;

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
     * @throws RoomRemovalException
     *             the template isn't finalized, the floor doesn't exist or the
     *             amount value is less than 1
     * @throws IllegalArgumentException
     *             parameters floor and amount must be positive. floor cannot be
     *             larger than {@link Hotel#getFloors()}.
     */
    void addRooms(int floor, int amount, RoomTemplate template) throws RoomRemovalException, IllegalArgumentException;

    /**
     * Removes a room from the hotel. This operation can fail if the room has
     * stays associated to it.
     * 
     * @param room
     *            the room to be removed
     * @throws RoomRemovalException
     *             the room has one or more stays
     * @throws IllegalArgumentException
     *             the room does not exist in the hotel
     */
    void removeRoom(Room room) throws RoomRemovalException, IllegalArgumentException;

    /**
     * Returns a blank RoomTemplate linked to this hotel's room extras and
     * types.
     * 
     * @return the blank RoomTemplate
     */
    RoomTemplate getBlankRoomTemplate();

    /**
     * Returns a HotelEditor for an already existing hotel.
     * 
     * @param hotel
     *            the hotel from which to create a HotelEditor
     * @return the HotelEditor
     */
    static HotelManager of(Hotel hotel) {
        // TODO: return an implementation of HotelEditor
        return null;
    }
}
