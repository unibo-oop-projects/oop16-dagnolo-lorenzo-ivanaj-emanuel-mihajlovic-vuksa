package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import com.google.common.base.Optional;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.StayExtraPriceDescriber;

/**
 * Utilities for stay extras.
 */
public class StayExtraUtilitiesDbImpl implements StayExtraUtilitiesDB {

    private final QueryManagement manager;

    /**
     * 
     */
    public StayExtraUtilitiesDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public Optional<StayExtraPriceDescriber> getStayExtra(final StayExtraPriceDescriber extra) throws SQLException {
        final String query = "SELECT descrizione,prezzo,aPersona FROM Supplemento WHERE descrizione = ?";
        StayExtraPriceDescriber stayExtra = null;
        ResultSet rs = manager.prepareQuery(query)
               .description(1, extra.getDescription())
               .selectPrepared();
        if (rs.next()) {
            stayExtra = new StayExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)), rs.getBoolean(3));
        }
        rs.close();
        manager.closePreparedStmt();

        return (stayExtra != null ? Optional.of(stayExtra) : Optional.absent());
    }

    @Override
    public Optional<Set<StayExtraPriceDescriber>> getStayExtras() throws SQLException {
        final String query = "SELECT descrizione,prezzo,aPersona FROM Supplemento";
        Set<StayExtraPriceDescriber> extras = new HashSet<>();
        ResultSet rs = manager.createQuery().selectNotPrepared(query);

        while (rs.next()) {
            extras.add(new StayExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)), rs.getBoolean(3))); 
        }
        rs.close();
        manager.closeStmt();

        return (extras == null ? Optional.absent() : Optional.of(Collections.unmodifiableSet(extras)));
    }
}
