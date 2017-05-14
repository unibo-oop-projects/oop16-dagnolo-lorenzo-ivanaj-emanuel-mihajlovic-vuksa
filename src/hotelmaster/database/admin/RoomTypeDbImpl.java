package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.pricing.Percentage;

/**
 * Manages the operations with room types (administrator level).
 */
public class RoomTypeDbImpl implements RoomTypeDB {

    private final QueryManagement manager;
    /**
     * 
     */
    RoomTypeDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public void createTypeOfRoom(final RoomTypePriceDescriber type) throws IllegalArgumentException {
        String query = "INSERT INTO TipoCamera (prezzo, descrizione, maxPosti,prezzoAggiuntivo) VALUES (?,?,?,?)";
        try {
            manager.prepareQuery(query).price(1, type.getPrice().getValue()) 
            .description(2, type.getDescription())
            .intValue(3, type.getMaxPeople()) 
            .price(4, type.getMissingPrice().getValue())
            .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The type of room already exists", e);
        }
    }

    @Override
    public void removeTypeOfRoom(final RoomTypePriceDescriber type) throws RoomRemovalException {
        String query = "DELETE FROM TipoCamera WHERE descrizione = ?";
        try {
            manager.prepareQuery(query).description(1, type.getDescription())
                               .delete();
        } catch (SQLException e) {
            throw new RoomRemovalException("This type of room cannot be removed", e);
        }
    }

    @Override
    public void modifyAllPrices(final Percentage perc) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = prezzo * ? ";
        manager.prepareQuery(query).price(1, perc.getValue()) 
                           .update();
    }

    @Override
    public void modifyPrice(final RoomTypePriceDescriber type) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query).price(1, type.getPrice().getValue())
                           .description(2, type.getDescription())
                           .update();
    }

}
