package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.utility.numbers.Product;

/**
 * Utilities for stay types.
 */
public class StayTypeUtilities extends PriceDescriberUtility<StayTypePriceDescriber> {

    private final QueryManager manager;
    /**
     * 
     */
    public StayTypeUtilities() { 
        this.manager = new QueryManagerImpl();
    }

    @Override
    public int getId(final StayTypePriceDescriber t) throws SQLException {
       return this.findPrimaryKey(t, "Pensione", "idPensione");
    }

    @Override
    public Set<StayTypePriceDescriber> getAll() throws SQLException {
        String query = "SELECT descrizione, prezzo FROM Pensione";
        ResultSet rs = manager.createQuery().selectNotPrepared(query);
        Set<StayTypePriceDescriber> stays = new HashSet<>();

        while (rs.next()) {
            stays.add(new StayTypePriceDescriber(rs.getString(1), Product.ofValue(rs.getDouble(2))));
        }
        rs.close();
        manager.close();

        return (stays.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(stays));
    }





    }


