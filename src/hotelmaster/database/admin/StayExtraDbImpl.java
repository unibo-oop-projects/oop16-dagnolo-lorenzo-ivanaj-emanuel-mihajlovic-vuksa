package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.StayExtraPriceDescriber;

/**
 * Manages the operations with the types of stay extra (administrator level).
 */
public class StayExtraDbImpl implements StayExtraDB {

    private final QueryManagement manager;
    /**
     * 
     */
    public StayExtraDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public void createStayExtra(final StayExtraPriceDescriber extra) throws IllegalArgumentException {
        String query = "INSERT INTO Supplemento (descrizione, prezzo, aPersona) VALUES (?,?,?)";
        try {
            manager.prepareQuery(query).description(1, extra.getDescription())
                               .price(2, extra.getPrice().getValue())
                               .intValue(3, extra.isPerPerson() ? 1 : 0)
                               .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The stay extra already exists", e);
        }
    }

    @Override
    public void removeStayExtra(final StayExtraPriceDescriber extra) throws RoomRemovalException {
        String query = "DELETE FROM Supplemento WHERE descrizione = ?";
        try {
            manager.prepareQuery(query).description(1, extra.getDescription())
                               .delete();
        } catch (SQLException e) {
            throw new RoomRemovalException("This stay extra cannot be removed", e);
        }
    }

    @Override
    public void modifyPriceOfExtra(final StayExtraPriceDescriber extra, final Additive newPrice) throws SQLException {
        String query = "UPDATE Supplemento SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, extra.getDescription())
                           .update();
    }

}
