package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.Additive;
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
     * @throws SQLException if a database access error occurs
     */
    void removeRoomExtra(RoomExtraPriceDescriber extra) throws SQLException;

    /**
     * Set a new price of a specific extra.
     * @param extra the extra that has to be modified.
     * @param newPrice the new price of the extra.
     * @throws SQLException if a database access error occurs
     */
    void modifyPriceOfRoomExtra(RoomExtraPriceDescriber extra, Additive newPrice) throws SQLException;

}