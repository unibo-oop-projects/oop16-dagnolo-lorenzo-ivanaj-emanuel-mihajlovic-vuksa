package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.Percentage;

/**
 * Manages the operations with room types (administrator level).
 */
public interface RoomTypeDB {

    /**
     * Create a new type of room.
     * @param type the type of room
     * @throws SQLException if that type already exists
     */
    void createTypeOfRoom(RoomTypePriceDescriber type) throws SQLException;

    /**
     * Removes a type of room.
     * @param type the type of room that has to be removed
     * @throws SQLException if a database access error occurs
     */
    void removeTypeOfRoom(RoomTypePriceDescriber type) throws SQLException;

    /**
     * Modify all the prices of room types.
     * @param perc the percentage to be applied to the old prices
     * @throws SQLException if a database access error occurs
     */
    void modifyAllPrices(Percentage perc) throws SQLException;

    /**
     * Modify the price of one type of room.
     * @param type the type which price has to be modified.
     * @param newPrice the new price of this type
     * @throws SQLException if a database access error occurs
     */
    void modifyPrice(RoomTypePriceDescriber type, Additive newPrice) throws SQLException;

}