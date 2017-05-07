package hotelmaster.db.controller;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Manages the interaction with the database when working with data.
 */
public interface QueryManagement {

    /**
     * Insert a integer value in the PreparedStatement.
     * @param index the index of argument in the query
     * @param value the value to be inserted
     * @return the class itself
     * @throws SQLException if parameters doesnt'correspond
     */
    QueryManagement intValue(int index, int value) throws SQLException;

    /**
     * Insert a price in the PreparedStatement.
     * @param index the index of argument in the query
     * @param value the value to be inserted
     * @return the class itself
     * @throws SQLException if parameters doesnt'correspond
     */
    QueryManagement price(int index, double value) throws SQLException;

    /**
     * Insert a description in the PreparedStatement.
     * @param index the index of argument in the query
     * @param value the value to be inserted
     * @return the class itself
     * @throws SQLException if parameters doesnt'correspond
     */
    QueryManagement description(int index, String value) throws SQLException;

    /**
     * Execute the INSERT or UPDATE query into the database.
     * @throws SQLException if a database access error occurs
     */
    void update() throws SQLException;

    /**
     * Performs a SELECT operation when using a PreparedStatement.
     * @return a ResultSet
     * @throws SQLException if a database access error occurs
     */
    ResultSet selectPrepared() throws SQLException;

    /**
     * Performs a SELECT operation when using a Statement.
     * @param query the query to be executed
     * @return a ResultSet
     * @throws SQLException if a database access error occurs
     */
    ResultSet selectNotPrepared(String query) throws SQLException;

    /**
     * Prepare the query to be created by the PreparedStatement.
     * @param query the query to be executed
     * @return the class itself
     * @throws SQLException if a database access error occurs
     */
    QueryManagement prepareQuery(String query) throws SQLException;

    /**
     * Create the Statement.
     * @return the class itself
     * @throws SQLException if a database access error occurs
     */
    QueryManagement createQuery() throws SQLException;

    /**
     * Performs a DELETE operation when using a PreparedStatement.
     * @throws SQLException if a database access error occurs
     */
    void delete() throws SQLException;

    /**
     * Close the Statement.
     * @throws SQLException if a database access error occurs
     */
    void closeStmt() throws SQLException;

    /**
     * Close the PreparedStatement.
     * @throws SQLException if a database access error occurs
     */
    void closePreparedStmt() throws SQLException;

}