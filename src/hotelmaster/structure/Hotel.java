package hotelmaster.structure;

import java.util.Set;

import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.reservations.Stay;
import hotelmaster.reservations.StayBuilder;
import hotelmaster.reservations.StayManager;

/**
 * The hotel containing all of its prices, rooms and stays.
 */
public interface Hotel {

    /**
     * Returns the amount of floors in the hotel (counting from 0).
     * 
     * @return the amount of floors
     */
    int getFloors();

    /**
     * Returns the prices for people in the hotel. This is a snapshot of the
     * prices of when the function is called.
     * 
     * @return the prices for people
     */
    Set<PersonPriceDescriber> getPersonPrices();

    /**
     * Returns the prices for room types in the hotel. This is a snapshot of the
     * prices of when the function is called.
     * 
     * @return the prices for types of rooms
     */
    Set<RoomTypePriceDescriber> getRoomTypes();

    /**
     * Returns the prices for room extras in the hotel. This is a snapshot of
     * the prices of when the function is called.
     * 
     * @return the prices for extras of rooms
     */
    Set<RoomExtraPriceDescriber> getRoomExtras();

    /**
     * Returns the prices for stay types in the hotel. This is a snapshot of the
     * prices of when the function is called.
     * 
     * @return the prices for types of stays
     */
    Set<StayTypePriceDescriber> getStayTypes();

    /**
     * Returns the prices for stay extras in the hotel. This is a snapshot of
     * the prices of when the function is called.
     * 
     * @return the prices for extras of stays
     */
    Set<StayExtraPriceDescriber> getStayExtras();

    /**
     * Returns all the rooms in the hotel. This is a snapshot of the rooms of
     * when the function is called.
     * 
     * @return the set of rooms
     */
    Set<Room> getRooms();

    /**
     * Returns all the stays in the hotel. This is a snapshot of the stays of
     * when the function is called.
     * 
     * @return the set of stays
     */
    Set<Stay> getStays();

    /**
     * Returns a new StayBuilder instance associated with this hotel.
     * 
     * @return the StayBuilder
     */
    StayBuilder getStayBuilder();

    /**
     * Returns the StayManager associated with this hotel and the given stay.
     * 
     * @param stay
     *            the stay to be modified
     * @return the StayManager
     * @throws IllegalArgumentException
     *             the stay does not exist in the hotel
     */
    StayManager getStayManager(Stay stay) throws IllegalArgumentException;
}
