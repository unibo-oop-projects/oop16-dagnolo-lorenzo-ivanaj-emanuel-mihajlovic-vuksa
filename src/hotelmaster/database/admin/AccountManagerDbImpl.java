package hotelmaster.database.admin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.exceptions.AccountException;
import hotelmaster.login.AccountLevel;

/**
 * Manages the accounts of administrator and secretaries.
 */
public class AccountManagerDbImpl implements AccountManagerDB {

    private final QueryManagement manager;

    /**
     * 
     */
    public AccountManagerDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public void addUserAccount(final String username, final String password) throws AccountException {
        String query = "INSERT INTO Account (tipo, username, password) VALUES (?,?,?)";
        try {
            manager.prepareQuery(query).intValue(1, 0)
                                       .description(2, username)
                                       .description(3, password)
                                       .update();
        } catch (SQLException e) {
            throw new AccountException("The username already exists");
        }
    }

    @Override
    public void removeUserAccount(final String username) throws SQLException {
        final String query = "DELETE FROM Account WHERE username = ? AND tipo = 1";
        manager.prepareQuery(query).description(1, username)
                                   .delete();
    }

    @Override
    public Map<String, AccountLevel> getAccounts() throws SQLException {
        final String query = "SELECT username, tipo FROM Account ORDER BY tipo";
        ResultSet rs = manager.createQuery().selectNotPrepared(query);

        Map<String, AccountLevel> map = new HashMap<>();
        while (rs.next()) {
            map.put(rs.getString(1), AccountLevel.of(rs.getInt(2)));
        }
        return map;
    }


}
