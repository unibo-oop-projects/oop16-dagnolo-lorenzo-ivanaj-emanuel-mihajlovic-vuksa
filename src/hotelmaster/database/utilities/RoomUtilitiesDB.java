package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Set;

import hotelmaster.structure.Room;

/**
 *  Utilities for the rooms.
 */
public interface RoomUtilitiesDB {

    /**
     * Get all the rooms available.
     * @return a {@link Set} of rooms
     * @throws SQLException if a database access error occurs
     */
   Set<Room> getRooms() throws SQLException;

}