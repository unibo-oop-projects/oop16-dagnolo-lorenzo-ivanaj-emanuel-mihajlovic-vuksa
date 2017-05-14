package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.RoomExtraPriceDescriber;

/**
 * Manages the operations on room extras (administrator level).
 */
public class RoomExtraDbImpl implements RoomExtraDB  {

    private final QueryManagement manager;
    /**
     * 
     */
    public RoomExtraDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public void createRoomExtra(final RoomExtraPriceDescriber extra) throws IllegalArgumentException {
        String query = "INSERT INTO ExtraCamera (descrizione, prezzo) VALUES (?,?)";
        try {
            manager.prepareQuery(query).description(1, extra.getDescription())
                                       .price(2, extra.getPrice().getValue())
                                       .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The extra already exists", e);
        }
    }

    @Override
    public void removeRoomExtra(final RoomExtraPriceDescriber extra) throws RoomRemovalException {
        String query = "DELETE FROM ExtraCamera WHERE descrizione = ?";
        try {
            manager.prepareQuery(query).description(1, extra.getDescription())
                                       .delete();
        } catch (SQLException e) {
            throw new RoomRemovalException("The room extra cannot be removed", e);
        }
    }

    @Override
    public void modifyPriceOfRoomExtra(final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "UPDATE ExtraCamera SET prezzo = ? WHERE descrizione = ? ";
        manager.prepareQuery(query).price(1, extra.getPrice().getValue())
                                   .description(2, extra.getDescription())
                                   .update();
    }

}
