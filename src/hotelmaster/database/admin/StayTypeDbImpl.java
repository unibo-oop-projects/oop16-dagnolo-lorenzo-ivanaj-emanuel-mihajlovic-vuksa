package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.StayTypePriceDescriber;

/**
 * Manages the operations with the types of stay (administrator level).
 */
public class StayTypeDbImpl implements StayTypeDB {

    private final QueryManagement manager;
    /**
     * 
     */
    public StayTypeDbImpl() { 
        this.manager = new QueryManagementImpl();
    }

    @Override
    public void createStayType(final StayTypePriceDescriber stay) throws IllegalArgumentException {
        String query = "INSERT INTO Pensione (descrizione, prezzo) VALUES (?,?)";
        try {
            manager.prepareQuery(query).description(1, stay.getDescription())
                               .price(2, stay.getPrice().getValue())
                               .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The stay type already exists", e);
        }
    }

    @Override
    public void removeStayType(final StayTypePriceDescriber type) throws RoomRemovalException {
        String query = "DELETE FROM Pensione WHERE descrizione = ?";
        try {
            manager.prepareQuery(query).description(1, type.getDescription())
                               .delete();
        } catch (SQLException e) {
            throw new RoomRemovalException("This stay type cannot be removed", e);
        }
    }

    @Override
    public void modifyPriceOfStay(final StayTypePriceDescriber type) throws SQLException {
        String query = "UPDATE Pensione SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query).price(1, type.getPrice().getValue())
                           .description(2, type.getDescription())
                           .update();
    }

}
