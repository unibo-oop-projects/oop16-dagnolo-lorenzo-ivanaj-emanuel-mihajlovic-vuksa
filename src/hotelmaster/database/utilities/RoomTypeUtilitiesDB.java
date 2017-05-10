package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Set;

import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * Utilities for room types.
 */
public interface RoomTypeUtilitiesDB {

    /**
     * Get the ID associated with the database.
     * @param rm the {@link RoomTypePriceDescriber}
     * @return the Primary Key of this Room Type
     * @throws SQLException if a database access error occurs
     */
    int getID(RoomTypePriceDescriber rm) throws SQLException;

    /**
     * Get the RoomTypePriceDescriber associated with the description.
     * @param type the type of the room 
     * @return the RoomTypePriceDescriber associated with the description
     * @throws SQLException if a database access error occurs
     */
    Optional<RoomTypePriceDescriber> getRoomType(RoomTypePriceDescriber type) throws SQLException;

    /**
     * Get all the types of room available.
     * @return a List of room types
     * @throws SQLException if a database access error occurs
     */
    Optional<Set<RoomTypePriceDescriber>> getTypesOfRoom() throws SQLException;

}