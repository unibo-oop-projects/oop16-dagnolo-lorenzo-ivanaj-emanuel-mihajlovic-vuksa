package hotelmaster.db.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Manages the interaction with the database when working with data.
 */
public class QueryManagementImpl implements QueryManagement {

    private Statement stmt;
    private PreparedStatement pstmt;
    private Connection conn = DatabaseConnectionImpl.getSingleton().getConnection();

    @Override
    public QueryManagement intValue(final int index, final int value) throws SQLException {
        this.pstmt.setInt(index, value);
        return this;
    }

    @Override
    public QueryManagement price(final int index, final double value) throws SQLException {
        this.pstmt.setDouble(index, value);
        return this;
    }

    @Override
    public QueryManagement description(final int index, final String value) throws SQLException {
        this.pstmt.setString(index, value);
        return this;
    }

    @Override
    public void update() throws SQLException {
        this.pstmt.executeUpdate();
        this.pstmt.close();
    }

    @Override
    public ResultSet selectPrepared(final String query) throws SQLException {
        ResultSet rs;
        rs = this.pstmt.executeQuery(query);
        this.pstmt.close();
        return rs;
    }

    @Override
    public ResultSet selectNotPrepared(final String query) throws SQLException {
        ResultSet rs;
        rs = this.stmt.executeQuery(query);
        this.stmt.close();
        return rs;
    }

    @Override
    public QueryManagement prepareQuery(final String query) throws SQLException {
        this.pstmt = this.conn.prepareStatement(query);
        return this;
    }

    @Override
    public QueryManagement createQuery() throws SQLException {
        this.stmt = this.conn.createStatement();
        return this;
    }

    @Override
    public void delete() throws SQLException {
        this.pstmt.execute();
        this.pstmt.close();
    }


}
