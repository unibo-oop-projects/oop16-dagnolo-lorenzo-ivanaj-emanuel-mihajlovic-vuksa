package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.pricing.Additive;
import hotelmaster.pricing.StayExtraPriceDescriber;

/**
 * Manages the operations with the types of stay extra (administrator level).
 */
public interface StayExtraDB {

    /**
     * Insert a new stay extra into the database.
     * @param extra the extra to be inserted
     * @throws SQLException if a database access error occurs
     */
    void createStayExtra(StayExtraPriceDescriber extra) throws SQLException;

    /**
     * Remove an existing stay extra from the database.
     * @param extra the extra to be removed
     * @throws SQLException if a database access error occurs
     */
    void removeStayExtra(StayExtraPriceDescriber extra) throws SQLException;

    /**
     * Modify the price of an existing extra.
     * @param extra the extra to be modified
     * @param newPrice the new price of the extra
     * @throws SQLException if a database access error occurs
     */
    void modifyPriceOfExtra(StayExtraPriceDescriber extra, Additive newPrice) throws SQLException;

}