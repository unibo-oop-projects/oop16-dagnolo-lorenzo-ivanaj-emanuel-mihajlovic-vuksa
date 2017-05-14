package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.RoomExtraPriceDescriber;

/**
 * Utilities for room extras.
 */
public class RoomExtraUtilitiesDbImpl implements RoomExtraUtilitiesDB {

    private final QueryManagement manager;
    /**
     * 
     */
    public RoomExtraUtilitiesDbImpl() { 
        this.manager = new QueryManagementImpl();
    }

    @Override
    public Set<RoomExtraPriceDescriber> getRoomExtras() throws SQLException { 
        String query = "SELECT descrizione,prezzo FROM ExtraCamera";
        Set<RoomExtraPriceDescriber> extras = new HashSet<>();
        ResultSet rs = manager.createQuery().selectNotPrepared(query);

        while (rs.next()) {
            extras.add(new RoomExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)))); 
        }
        rs.close();
        manager.closeStmt();

        return (extras.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(extras));
    }

    @Override
    public Optional<RoomExtraPriceDescriber> getExtraByDescription(final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "SELECT descrizione,prezzo FROM ExtraCamera WHERE descrizione = ?";
        RoomExtraPriceDescriber rm = null;
        ResultSet rs = manager.prepareQuery(query).description(1, extra.getDescription())
                                          .selectPrepared();
        if (rs.next()) {
            rm = new RoomExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)));
        }
        manager.closePreparedStmt();

        return (rm == null ? Optional.empty() : Optional.of(rm));
    }

}
