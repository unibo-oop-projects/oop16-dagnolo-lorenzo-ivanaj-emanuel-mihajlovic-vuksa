package hotelmaster.login;

import java.util.Optional;

// TODO: Create, delete account
/**
 * Allows validation by username and password from an abstract account source.
 */
public interface Login {

    /**
     * Validates the username-password combination.
     * 
     * @param username
     *            the username
     * @param password
     *            the password
     * @return the level of privilege of the account, empty if the login failed
     */
    Optional<AccountLevel> login(String username, String password);

    /**
     * Adds an account, if the username doesn't already exist.
     * 
     * @param username
     *            the username of the new account
     * @param password
     *            the password of the new account
     * @throws IllegalArgumentException
     *             the username already exists
     */
    void addAccount(String username, String password) throws IllegalArgumentException;

    /**
     * Removes an account, if the username exists.
     * 
     * @param username
     *            the username of the new account
     * @throws IllegalArgumentException
     *             the username doesn't exist
     */
    void removeAccount(String username) throws IllegalArgumentException;

    /**
     * Changes the password of an account, if it exists.
     * 
     * @param username
     *            the username of the account
     * @param oldPassword
     *            the old password
     * @param newPassword
     *            the new password
     * @throws IllegalArgumentException
     *             the username of the account
     */
    void changePassword(String username, String oldPassword, String newPassword) throws IllegalArgumentException;
}
