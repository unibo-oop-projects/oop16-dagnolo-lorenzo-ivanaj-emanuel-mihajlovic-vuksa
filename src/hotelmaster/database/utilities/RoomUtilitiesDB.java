package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Optional;

import hotelmaster.structure.Room;

/**
 *  Utilities for the rooms.
 */
public interface RoomUtilitiesDB {

    /**
     * Get a room identified by its number and the number of the floor.
     * @param r the room
     * @return the room
     * @throws SQLException if a database access error occurs
     */
    Optional<Room> getRoom(Room r) throws SQLException;

}