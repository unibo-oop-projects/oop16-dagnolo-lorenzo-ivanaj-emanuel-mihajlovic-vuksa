package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.utility.numbers.Product;

/**
 * Utilities for person prices.
 */
public class PersonPriceUtilities extends PriceDescriberUtility<PersonPriceDescriber> {

    private final QueryManager manager;

    /**
     * 
     */
    public PersonPriceUtilities() {
        this.manager = new QueryManagerImpl();
    }

    @Override
    public Set<PersonPriceDescriber> getAll() throws SQLException {
        String query = "SELECT descrizione, prezzo FROM TipoPersona";
        ResultSet rs = manager.createQuery().selectNotPrepared(query);
        Set<PersonPriceDescriber> prices = new HashSet<>();
        while (rs.next()) {
            prices.add(new PersonPriceDescriber(rs.getString(1), Product.ofValue(rs.getDouble(2))));
        }
        rs.close();
        manager.close();

        return (prices.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(prices));
    }

    @Override
    public int getId(final PersonPriceDescriber t) throws SQLException {
       return this.findPrimaryKey(t, "TipoPersona", "idTipoPersona");
    }


}
