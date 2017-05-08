package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.Additive;

/**
 * Manages the operations on room extras (administrator level).
 */
public class RoomExtraDbImpl implements RoomExtraDB  {
    /**
     * 
     */
    public RoomExtraDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public void createRoomExtra(final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "INSERT INTO ExtraCamera (descrizione, prezzo) VALUES (?,?)";
        manager.prepareQuery(query).description(1, extra.getDescription())
                           .price(2, extra.getPrice().getValue())
                           .update();
    }

    @Override
    public void removeRoomExtra(final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "DELETE FROM ExtraCamera WHERE descrizione = ?";
        manager.prepareQuery(query).description(1, extra.getDescription())
                           .delete();
    }

    @Override
    public void modifyPriceOfRoomExtra(final RoomExtraPriceDescriber extra, final Additive newPrice) throws SQLException {
        String query = "UPDATE ExtraCamera SET prezzo = ? WHERE descrizione = ? ";
        manager.prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, extra.getDescription())
                           .update();
    }

}
