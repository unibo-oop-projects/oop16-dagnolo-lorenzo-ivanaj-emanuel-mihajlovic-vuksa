package hotelmaster.database.utilities;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Set;

import hotelmaster.pricing.PersonPriceDescriber;

/**
 * Utilities for person prices.
 */
public interface PersonPriceUtilitiesDB {

/**
    * Get the {@link PersonPriceDescriber} associated with its description.
    * @param person the {@link PersonPriceDescriber}
    * @return a {@link PersonPriceDescriber}
    * @throws SQLException if a database access error occurs
*/
    Optional<PersonPriceDescriber> getPersonPrice(PersonPriceDescriber person) throws SQLException;

/**
    * Get all the {@link PersonPriceDescriber}.
    * @return a Set of {@link PersonPriceDescriber}
    * @throws SQLException if a database access error occurs
    */
    Optional<Set<PersonPriceDescriber>> getPersonPrices() throws SQLException;

}