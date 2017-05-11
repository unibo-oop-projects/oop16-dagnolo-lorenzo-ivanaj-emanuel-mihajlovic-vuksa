package hotelmaster.database.admin;

import java.sql.SQLException;
import java.util.Map;

import hotelmaster.exceptions.AccountException;
import hotelmaster.login.AccountLevel;

/**
 * Manages the accounts of administrator and secretaries.
 */
public interface AccountManagerDB {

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
     * @return a {@link Map} of (KEY: username, VALUE: the {@link AccountLevel} of this account).
     * Note: this Map contains at least the admin account, which always represents the first entry.
     * @throws SQLException if a database access error occurs
     */
    Map<String, AccountLevel> getAccounts() throws SQLException;

}