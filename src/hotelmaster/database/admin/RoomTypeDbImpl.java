package hotelmaster.database.admin;

import java.sql.SQLException;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.Percentage;

/**
 * Manages the operations with room types (administrator level).
 */
public class RoomTypeDbImpl implements RoomTypeDB {

    /**
     * 
     */
    RoomTypeDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public void createTypeOfRoom(final RoomTypePriceDescriber type) throws SQLException {
       String query = "INSERT INTO TipoCamera (prezzo, descrizione, maxPosti,prezzoAggiuntivo) VALUES (?,?,?,?)";
       manager.prepareQuery(query).price(1, type.getPrice().getValue()) 
                          .description(2, type.getDescription())
                          .intValue(3, type.getMaxPeople()) 
                          .price(4, type.getMissingPrice().getValue())
                          .update();
    }

    @Override
    public void removeTypeOfRoom(final RoomTypePriceDescriber type) throws SQLException {
        String query = "DELETE FROM TipoCamera WHERE descrizione = ?";
        manager.prepareQuery(query).description(1, type.getDescription())
                           .delete();
    }

    @Override
    public void modifyAllPrices(final Percentage perc) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = prezzo * ? ";
        manager.prepareQuery(query).price(1, perc.getValue()) 
                           .update();
    }

    @Override
    public void modifyPrice(final RoomTypePriceDescriber type, final Additive newPrice) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, type.getDescription())
                           .update();
    }

}
