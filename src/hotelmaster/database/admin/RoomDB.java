package hotelmaster.database.admin;

import java.sql.SQLException;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.structure.Room;
/**
 * Manages the operations on the rooms (administrator level).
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

}