package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.Percentage;
import hotelmaster.pricing.StayTypePriceDescriber;

/**
 * Utilities for stay types.
 */
public class StayTypeUtilitiesDbImpl implements StayTypeUtilitiesDB {
    /**
     * 
     */
    public StayTypeUtilitiesDbImpl() { }

    private final QueryManagement manager = new QueryManagementImpl();

    @Override
    public Optional<Set<StayTypePriceDescriber>> getAllStayTypes() throws SQLException {
        String query = "SELECT descrizione, prezzo FROM Pensione";
        ResultSet rs = manager.createQuery().selectNotPrepared(query);
        Set<StayTypePriceDescriber> stays = new HashSet<>();

        while (rs.next()) {
            stays.add(new StayTypePriceDescriber(rs.getString(1), Percentage.ofValue(rs.getDouble(2))));
        }
        rs.close();
        manager.closeStmt();

        return (stays == null ? Optional.empty() : Optional.of(Collections.unmodifiableSet(stays)));
    }
}
