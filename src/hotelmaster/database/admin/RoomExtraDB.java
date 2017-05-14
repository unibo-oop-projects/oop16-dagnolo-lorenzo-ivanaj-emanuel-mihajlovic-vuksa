package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.exceptions.RoomRemovalException;
/**
 * Manages the operations on room extras (administrator level).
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
     * @throws RoomRemovalException 
     */
    void removeRoomExtra(RoomExtraPriceDescriber extra) throws RoomRemovalException;

    /**
     * Set a new price of a specific extra.
     * @param extra the extra that has to be modified.
     * @throws SQLException if a database access error occurs
     */
    void modifyPriceOfRoomExtra(RoomExtraPriceDescriber extra) throws SQLException;

}