package hotelmaster.database.admin;

import java.sql.SQLException;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.pricing.Percentage;

/**
 * Manages the operations with the types of stay (administrator level).
 */
public class StayTypeDbImpl implements StayTypeDB {

    /**
     * 
     */
    public StayTypeDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public void createStayType(final StayTypePriceDescriber stay) throws SQLException {
        String query = "INSERT INTO Pensione (descrizione, prezzo) VALUES (?,?)";
        manager.prepareQuery(query).description(1, stay.getDescription())
                           .price(2, stay.getPrice().getValue())
                           .update();
    }

    @Override
    public void removeStayType(final StayTypePriceDescriber type) throws SQLException {
        String query = "DELETE FROM Pensione WHERE descrizione = ?";
        manager.prepareQuery(query).description(1, type.getDescription())
                           .delete();
    }

    @Override
    public void modifyPriceOfStay(final StayTypePriceDescriber type, final Percentage newPrice) throws SQLException {
        String query = "UPDATE Pensione SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, type.getDescription())
                           .update();
    }

}
