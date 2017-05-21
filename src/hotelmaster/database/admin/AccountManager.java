package hotelmaster.database.admin;

import java.sql.SQLException;
import java.util.Set;

import hotelmaster.exceptions.AccountException;

/**
 * Manages the accounts of administrator and secretaries.
 */
public interface AccountManager {

    /**
     * Add a new secretary account.
     * @param username the username 
     * @param password the password
     * @throws AccountException if the username already exits
     */
    void addUserAccount(String username, String password) throws AccountException;

    /**
     * Remove an existing secretary account.
     * @param username the username
     * @throws SQLException if a database access error occurs
     */
    void removeUserAccount(String username) throws SQLException;

    /**
     * Get all the existing account in the database.
     * @return a {@link Set} of secretary accounts
     * @throws SQLException if a database access error occurs
     */
    Set<String> getAccounts() throws SQLException;

}