package hotelmaster.db.controller;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Manages the connectivity with the database.
 */
public final class DatabaseConnectionImpl implements DatabaseConnection {

    private static DatabaseConnectionImpl db;
    private Connection conn = null;
    private final String url = "jdbc:sqlite:";
    private final String dbName = "hotelmaster.db";
    private final String driver = "org.sqlite.JDBC";

    private DatabaseConnectionImpl() {
        try {
            Class.forName(this.driver).newInstance();
            this.conn = DriverManager.getConnection(this.url + System.getProperty("user.home") + File.separator + this.dbName);
            System.out.println("Connection to the database " + this.dbName + " established");
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * @return the Singleton of this class.
     */
    public static DatabaseConnectionImpl getSingleton() {
       if (db == null) {
            db = new DatabaseConnectionImpl();
        }
         return db;
    }

    @Override
    public Connection getConnection() {
        return this.conn;
    }

    @Override
    public void closeConnection() throws SQLException {
        if (this.conn != null && !this.conn.isClosed()) {
            try {
                this.conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

}
