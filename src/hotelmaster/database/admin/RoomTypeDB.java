package hotelmaster.database.admin;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.Percentage;

/**
 * Types of Room within the Database.
 */
public interface RoomTypeDB {

    /**
     * Get the ID associated with the database.
     * @param rm the {@link RoomTypePriceDescriber}
     * @return the Primary Key of this Room Type
     * @throws SQLException if a database access error occurs
     */
    int getID(RoomTypePriceDescriber rm) throws SQLException;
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
     * Get all the types of room available.
     * @return a List of room types
     * @throws SQLException if a database access error occurs
     */
    Optional<Set<RoomTypePriceDescriber>> getTypesOfRoom() throws SQLException;

    /**
     * Modify all the prices of room types.
     * @param perc the percentage to be applied to the old prices
     * @throws SQLException if a database access error occurs
     */
    void modifyAllPrices(Percentage perc) throws SQLException;

    /**
     * Get the RoomTypePriceDescriber associated with the description.
     * @param type the type of the room 
     * @return the RoomTypePriceDescriber associated with the description
     * @throws SQLException if a database access error occurs
     */
    Optional<RoomTypePriceDescriber> getRoomType(RoomTypePriceDescriber type) throws SQLException;

    /**
     * Modify the price of one type of room.
     * @param type the type which price has to be modified.
     * @param newPrice the new price of this type
     * @throws SQLException if a database access error occurs
     */
    void modifyPrice(RoomTypePriceDescriber type, Additive newPrice) throws SQLException;

}