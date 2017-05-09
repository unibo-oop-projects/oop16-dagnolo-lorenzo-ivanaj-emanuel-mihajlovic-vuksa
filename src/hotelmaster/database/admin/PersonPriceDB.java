package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.pricing.Additive;

/**
 * Manages the operations with person prices (administrator level).
 */
public interface PersonPriceDB {

    /**
     * Insert a new person price into the database.
     * @param person the person price to be inserted.
     * @throws SQLException if a database access error occurs
     */
    void createPersonPrice(PersonPriceDescriber person) throws SQLException;

    /**
     * Modify the price of an existing price describer in the database.
     * @param person the person price to be modified
     * @param newPrice the new price of that person
     * @throws SQLException if a database access error occurs
     */
    void modifyPersonPrice(PersonPriceDescriber person, Additive newPrice) throws SQLException;

    /**
     * Remove an existing person price from the database.
     * @param person the person price to be removed
     * @throws SQLException if a database access error occurs
     */
    void removePersonPrice(PersonPriceDescriber person) throws SQLException;

}