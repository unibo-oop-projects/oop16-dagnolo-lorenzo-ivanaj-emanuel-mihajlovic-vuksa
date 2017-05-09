package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.Percentage;
import hotelmaster.pricing.PersonPriceDescriber;

/**
 * Utilities for person prices.
 */
public class PersonPriceUtilitiesDbImpl implements PersonPriceUtilitiesDB {

    private final QueryManagement manager;

    /**
     * 
     */
    public PersonPriceUtilitiesDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
        public Optional<PersonPriceDescriber> getPersonPrice(final PersonPriceDescriber person) throws SQLException {
        final String query = "SELECT descrizione, prezzo FROM TipoPersona WHERE descrizione = ?";
        PersonPriceDescriber personPrice = null;
        ResultSet rs = manager.prepareQuery(query)
                              .description(1, person.getDescription())
                              .selectPrepared();
        if (rs.next()) {
            personPrice = new PersonPriceDescriber(rs.getString(1), Percentage.ofValue(rs.getDouble(2)));
        }
        rs.close();
        manager.closePreparedStmt();

        return (personPrice != null ? Optional.of(personPrice) : Optional.empty());
    }

    @Override
        public Optional<Set<PersonPriceDescriber>> getPersonPrices() throws SQLException {
        String query = "SELECT descrizione, prezzo FROM TipoPersona";
        ResultSet rs = manager.createQuery().selectNotPrepared(query);
        Set<PersonPriceDescriber> prices = new HashSet<>();
        while (rs.next()) {
            prices.add(new PersonPriceDescriber(rs.getString(1), Percentage.ofValue(rs.getDouble(2))));
        }
        rs.close();
        manager.closeStmt();

        return (prices.isEmpty() ? Optional.empty() : Optional.of(prices));  
    }

}
