package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.exceptions.PersonPriceRemovalException;
import hotelmaster.pricing.PersonPriceDescriber;

/**
 * Manages the operations with person prices (administrator level).
 */
public interface PersonPriceDB {

    /**
     * Insert a new person price into the database.
     * @param person the person price to be inserted.
     * @throws IllegalArgumentException if the person price already exists
     */
    void createPersonPrice(PersonPriceDescriber person) throws IllegalArgumentException;

    /**
     * Modify the price of an existing price describer in the database.
     * @param person the person price to be modified
     * @throws SQLException if a database access error occurs
     */
    void modifyPersonPrice(PersonPriceDescriber person) throws SQLException;

    /**
     * Remove an existing person price from the database.
     * @param person the person price to be removed
     * @throws PersonPriceRemovalException if the person price cannot be removed
     */
    void removePersonPrice(PersonPriceDescriber person) throws PersonPriceRemovalException;

}