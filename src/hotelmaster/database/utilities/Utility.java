package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Set;

/**
 * A generic class for utilities.
 * @param <T> 
 */
public abstract class Utility <T> {
    /**
     * Get all the available instances of T.
     * @return a set of {@link T}
     * @throws SQLException if a database access error occurs
     */
    abstract Set<T> getAll() throws SQLException;
}
