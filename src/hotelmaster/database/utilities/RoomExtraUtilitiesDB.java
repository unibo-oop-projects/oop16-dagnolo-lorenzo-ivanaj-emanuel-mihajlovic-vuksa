package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Set;

import hotelmaster.pricing.RoomExtraPriceDescriber;

/**
 * Utilities for room extras.
 */
public interface RoomExtraUtilitiesDB {

    /**
     * Get all the room extras available within the database.
     * @return a List of room extras
     * @throws SQLException if a database access error occurs
     */
    Set<RoomExtraPriceDescriber> getRoomExtras() throws SQLException;

    /**
     * Get a RoomExtraPriceDescriber by description.
     * @param extra the room extra
     * @return a RoomExtraPriceDescriber of that room extra
     * @throws SQLException if a database access error occurs
     */
    Optional<RoomExtraPriceDescriber> getExtraByDescription(RoomExtraPriceDescriber extra) throws SQLException;

}