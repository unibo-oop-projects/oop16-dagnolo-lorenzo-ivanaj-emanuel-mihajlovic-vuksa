package hotelmaster.login;

import java.util.Optional;

/**
 * Allows validation by username and password from an abstract account source.
 *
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
}
