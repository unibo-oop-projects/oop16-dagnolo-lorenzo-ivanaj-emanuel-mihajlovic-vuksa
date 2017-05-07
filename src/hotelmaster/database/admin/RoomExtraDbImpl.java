package hotelmaster.database.admin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.Additive;

/**
 * Manages the extras of a room within the database.
 */
public class RoomExtraDbImpl implements RoomExtraDB  {
    /**
     * 
     */
    public RoomExtraDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public int getID(final RoomExtraPriceDescriber rm) throws SQLException {
        String roomextra = "SELECT idExtra FROM ExtraCamera WHERE descrizione = ?";
        ResultSet rs = manager.prepareQuery(roomextra).description(1, rm.getDescription()).selectPrepared();
        int value = rs.getInt(1);
        rs.close();
        manager.closePreparedStmt();
        return value;
    }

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
    public Optional<Set<RoomExtraPriceDescriber>> getRoomExtras() throws SQLException { 
        String query = "SELECT descrizione,prezzo FROM ExtraCamera";
        Set<RoomExtraPriceDescriber> extras = new HashSet<>();
        ResultSet rs = manager.createQuery().selectNotPrepared(query);

        while (rs.next()) {
            extras.add(new RoomExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)))); 
        }
        rs.close();
        manager.closeStmt();

        return (extras == null ? Optional.empty() : Optional.of(Collections.unmodifiableSet(extras)));
    }

    @Override
    public void modifyPriceOfRoomExtra(final RoomExtraPriceDescriber extra, final Additive newPrice) throws SQLException {
        String query = "UPDATE ExtraCamera SET prezzo = ? WHERE descrizione = ? ";
        manager.prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, extra.getDescription())
                           .update();
    }

    @Override
    public Optional<RoomExtraPriceDescriber> getExtraByDescription(final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "SELECT descrizione,prezzo FROM ExtraCamera WHERE descrizione = ?";
        RoomExtraPriceDescriber rm = null;
        ResultSet rs = manager.prepareQuery(query).description(1, extra.getDescription())
                                          .selectPrepared();
        if (rs.next()) {
            rm = new RoomExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)));
        }
        manager.closePreparedStmt();

        return (rm == null ? Optional.empty() : Optional.of(rm));
    }

}
