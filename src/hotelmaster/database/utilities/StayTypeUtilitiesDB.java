package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Set;

import hotelmaster.pricing.StayTypePriceDescriber;

/**
 * Utilities for stay types.
 */
public interface StayTypeUtilitiesDB {

    /**
     * Get all the {@link StayTypePriceDescriber} available.
     * @return a Set of {@link StayTypePriceDescriber} available
     * @throws SQLException if a database access error occurs
     */
    Optional<Set<StayTypePriceDescriber>> getAllStayTypes() throws SQLException;

}