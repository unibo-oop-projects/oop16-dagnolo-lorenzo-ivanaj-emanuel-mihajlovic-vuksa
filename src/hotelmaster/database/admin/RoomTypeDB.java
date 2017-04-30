package hotelmaster.database.admin;

import java.sql.SQLException;
import java.util.List;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.utility.numbers.Percentage;

/**
 * Types of Room within the Database.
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
     * @param type the type that has to be removed
     * @throws SQLException if a database access error occurs
     */
    void removeTypeOfRoom(RoomTypePriceDescriber type) throws SQLException;

    /**
     * Get all the types of room available.
     * @return a List of room types
     * @throws SQLException if a database access error occurs
     */
    List<RoomTypePriceDescriber> getTypesOfRoom() throws SQLException;

    /**
     * Modify all the prices of room types.
     * @param perc the percentage to be applied to the old prices
     * @throws SQLException if a database access error occurs
     */
    void modifyPriceTypeOfRoom(Percentage perc) throws SQLException;

}