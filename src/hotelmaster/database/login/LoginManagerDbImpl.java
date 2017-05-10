package hotelmaster.database.login;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.google.common.base.Optional;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.login.AccountLevel;

/**
 * Manages the login within the database.
 */
public class LoginManagerDbImpl implements LoginManagerDB {

    private final QueryManagement manager;

    /**
     * 
     */
    public LoginManagerDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public Optional<AccountLevel> logIn(final String username, final String password) throws SQLException {
        final String query = "SELECT tipo FROM Account WHERE username = ? AND password = ?";
        AccountLevel accountLevel = null;
        ResultSet rs = manager.prepareQuery(query)
                              .description(1, username)
                              .description(2, password)
                              .selectPrepared();
        if (rs.next()) {
            accountLevel = AccountLevel.of(rs.getInt(1));
        }
        rs.close();
        manager.closePreparedStmt();

        return (accountLevel != null ? Optional.of(accountLevel) : Optional.absent());
    }

    @Override
    public Optional<AccountLevel> changePassword(final String username, final String password, final String newPassword) throws SQLException {
        Optional<AccountLevel> login = this.logIn(username, password);
        if (login.isPresent()) {
            final String query = "UPDATE Account SET password = ? WHERE username = ?";
            manager.prepareQuery(query).description(1, newPassword)
                                       .description(2, username)
                                       .update();
            return login;
        } else {
            return Optional.absent();
        }
    }

}
