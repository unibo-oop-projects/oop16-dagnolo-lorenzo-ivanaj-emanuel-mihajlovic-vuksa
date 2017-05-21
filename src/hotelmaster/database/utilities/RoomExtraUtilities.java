package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.utility.numbers.Sum;

/**
 * Utilities for room extras.
 */
public class RoomExtraUtilities extends PriceDescriberUtility<RoomExtraPriceDescriber> {

    private final QueryManager manager;
    /**
     * 
     */
    public RoomExtraUtilities() { 
        this.manager = new QueryManagerImpl();
    }

    @Override
    public Set<RoomExtraPriceDescriber> getAll() throws SQLException { 
        String query = "SELECT descrizione,prezzo FROM ExtraCamera";
        Set<RoomExtraPriceDescriber> extras = new HashSet<>();
        ResultSet rs = manager.createQuery().selectNotPrepared(query);

        while (rs.next()) {
            extras.add(new RoomExtraPriceDescriber(rs.getString(1), Sum.ofValue(rs.getDouble(2)))); 
        }
        rs.close();
        manager.close();

        return (extras.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(extras));
    }

    @Override
    int getId(final RoomExtraPriceDescriber t) throws SQLException {
        return this.findPrimaryKey(t, "ExtraCamera", "idExtra");
    }

}
