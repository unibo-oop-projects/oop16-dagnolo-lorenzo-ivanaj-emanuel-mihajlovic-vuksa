package hotelmaster.database.admin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.pricing.Percentage;

/**
 * Manages the types of stay within the database.
 */
public class StayTypeDbImpl extends QueryManagementImpl implements StayTypeDB {

    @Override
    public void createStayType(final StayTypePriceDescriber stay) throws SQLException {
        String query = "INSERT INTO Pensione (descrizione, prezzo) VALUES (?,?)";
        prepareQuery(query).description(1, stay.getDescription())
                           .price(2, stay.getPrice().getValue())
                           .update();
    }

    @Override
    public void removeStayType(final StayTypePriceDescriber type) throws SQLException {
        String query = "DELETE FROM Pensione WHERE descrizione = ?";
        prepareQuery(query).description(1, type.getDescription())
                           .delete();
    }

    @Override
    public void modifyPriceOfStay(final StayTypePriceDescriber type, final Percentage newPrice) throws SQLException {
        String query = "UPDATE Pensione SET prezzo = ? WHERE descrizione = ?";
        prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, type.getDescription())
                           .update();
    }

    @Override
    public Optional<Set<StayTypePriceDescriber>> getAllStayTypes() throws SQLException {
        String query = "SELECT descrizione, prezzo FROM Pensione";
        ResultSet rs = createQuery().selectNotPrepared(query);
        Set<StayTypePriceDescriber> stays = new HashSet<>();

        while (rs.next()) {
            stays.add(new StayTypePriceDescriber(rs.getString(1), Percentage.ofValue(rs.getDouble(2))));
        }
        rs.close();
        closeStmt();

        return (stays == null ? Optional.empty() : Optional.of(Collections.unmodifiableSet(stays)));
    }
}
