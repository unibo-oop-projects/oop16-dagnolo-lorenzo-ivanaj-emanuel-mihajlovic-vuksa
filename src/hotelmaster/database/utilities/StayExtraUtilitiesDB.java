package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Set;
import com.google.common.base.Optional;

import hotelmaster.pricing.StayExtraPriceDescriber;

/**
 * Utilities for stay extras.
 */
public interface StayExtraUtilitiesDB {

    /**
     * Get a stay extra associated with its description.
     * @param extra the extra with its description
     * @return the extra
     * @throws SQLException if a database access error occurs.
     */
    Optional<StayExtraPriceDescriber> getStayExtra(StayExtraPriceDescriber extra) throws SQLException;

    /**
     * Get all the stay extras available.
     * @return a set of {@link StayExtraPriceDescriber}
     * @throws SQLException if a database access error occurs.
     */
    Optional<Set<StayExtraPriceDescriber>> getStayExtras() throws SQLException;

}