package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.StayExtraPriceDescriber;

/**
 * Manages the operations with the types of stay extra (administrator level).
 */
public class StayExtraDbImpl implements StayExtraDB {
    /**
     * 
     */
    public StayExtraDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public void createStayExtra(final StayExtraPriceDescriber extra) throws SQLException {
        String query = "INSERT INTO Supplemento (descrizione, prezzo, aPersona) VALUES (?,?,?)";
        manager.prepareQuery(query).description(1, extra.getDescription())
                           .price(2, extra.getPrice().getValue())
                           .intValue(3, extra.isPerPerson() ? 1 : 0)
                           .update();
    }

    @Override
    public void removeStayExtra(final StayExtraPriceDescriber extra) throws SQLException {
        String query = "DELETE FROM Supplemento WHERE descrizione = ?";
        manager.prepareQuery(query).description(1, extra.getDescription())
                           .delete();
    }

    @Override
    public void modifyPriceOfExtra(final StayExtraPriceDescriber extra, final Additive newPrice) throws SQLException {
        String query = "UPDATE Supplemento SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, extra.getDescription())
                           .update();
    }

}
