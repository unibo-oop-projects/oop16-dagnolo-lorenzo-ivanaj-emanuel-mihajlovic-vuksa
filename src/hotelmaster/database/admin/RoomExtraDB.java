package hotelmaster.database.admin;

import java.sql.SQLException;
import java.util.List;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.utility.numbers.Additive;
/**
 * Manages the extras of a room within the database.
 */
public interface RoomExtraDB {

    /**
     * Insert a new room extra into the database.
     * @param extra the extra that has to be inserted
     * @throws SQLException if that extra already exists
     */
    void createRoomExtra(RoomExtraPriceDescriber extra) throws SQLException;

    /**
     * Remove a room extra from the database.
     * @param extra the extra that has to be removed
     * @throws SQLException if a database access error occurs
     */
    void removeRoomExtra(RoomExtraPriceDescriber extra) throws SQLException;

    /**
     * Get all the room extras available within the database.
     * @return a List of room extras
     * @throws SQLException if a database access error occurs
     */
    List<RoomExtraPriceDescriber> getRoomExtras() throws SQLException;

    /**
     * Set a new price of a specific extra.
     * @param extra the extra that has to be modified.
     * @param newPrice the new price of the extra.
     * @throws SQLException if a database access error occurs
     */
    void modifyPriceOfRoomExtra(RoomExtraPriceDescriber extra, Additive newPrice) throws SQLException;

    /**
     * Get a RoomExtraPriceDescriber by description.
     * @param description the description of the extra
     * @return a RoomExtraPriceDescriber of that room extra
     * @throws SQLException if a database access error occurs
     */
    RoomExtraPriceDescriber getExtraByDescription(String description) throws SQLException;

}