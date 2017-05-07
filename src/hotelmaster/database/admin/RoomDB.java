package hotelmaster.database.admin;

import java.sql.SQLException;
import java.util.Optional;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.structure.Room;
/**
 * Manages the Rooms within the database.
 */
public interface RoomDB {

    /**
     * Insert a new {@link Room} into the database.
     * @param r the room to be inserted
     * @throws SQLException if a database access error occurs 
     */
    void createRoom(Room r) throws SQLException;

    /**
     * Modify the room's type.
     * @param type the new type of the room
     * @param r the room that has to be modified
     * @throws SQLException if a database access error occurs
     */
    void modifyTypeOfRoom(RoomTypePriceDescriber type, Room r) throws SQLException;

    /**
     * Associate an existing extra with a room. 
     * @param r the room
     * @param extra the extra to be inserted
     * @throws SQLException if a database access error occurs
     */
    void addExtra(Room r, RoomExtraPriceDescriber extra) throws SQLException;

    /**
     * Remove an existing room from the database.
     * @param r the room to be removed
     * @throws SQLException if a database access error occurs
     */
    void removeRoom(Room r) throws SQLException;

    /**
     * Get a room identified by its number and the number of the floor.
     * @param r the room
     * @return the room
     * @throws SQLException if a database access error occurs
     */
    Optional<Room> getRoom(Room r) throws SQLException;

}