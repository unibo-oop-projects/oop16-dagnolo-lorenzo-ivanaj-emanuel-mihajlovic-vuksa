package hotelmaster.database.admin;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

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
     * @param description the type of room that has to be removed
     * @throws SQLException if a database access error occurs
     */
    void removeTypeOfRoom(String description) throws SQLException;

    /**
     * Get all the types of room available.
     * @return a List of room types
     * @throws SQLException if a database access error occurs
     */
    Optional<List<RoomTypePriceDescriber>> getTypesOfRoom() throws SQLException;

    /**
     * Modify all the prices of room types.
     * @param perc the percentage to be applied to the old prices
     * @throws SQLException if a database access error occurs
     */
    void modifyAllPrices(Percentage perc) throws SQLException;

    /**
     * Get the RoomTypePriceDescriber associated with the description.
     * @param description the description of the room type
     * @return the RoomTypePriceDescriber associated with the description
     * @throws SQLException if a database access error occurs
     */
    Optional<RoomTypePriceDescriber> getRoomType(String description) throws SQLException;

}