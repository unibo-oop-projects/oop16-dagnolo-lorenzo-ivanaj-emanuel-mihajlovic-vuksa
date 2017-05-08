package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.Percentage;
import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * Utilities for room types.
 */
public class RoomTypeUtilitiesDbImpl implements RoomTypeUtilitiesDB {

    /**
     * 
     */
    public RoomTypeUtilitiesDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public int getID(final RoomTypePriceDescriber rm) throws SQLException {
        String typequery = "SELECT idTipo FROM TipoCamera WHERE descrizione = ?";
        ResultSet rs = manager.prepareQuery(typequery).description(1, rm.getDescription()).selectPrepared();
        int value = rs.getInt(1);
        rs.close();
        manager.closePreparedStmt();

        return value;
    }

    @Override
    public Optional<RoomTypePriceDescriber> getRoomType(final RoomTypePriceDescriber type) throws SQLException {
       String query = "SELECT descrizione,prezzo, prezzoAggiuntivo,maxPosti FROM TipoCamera WHERE descrizione = ?";
       ResultSet rs = manager.prepareQuery(query).description(1, type.getDescription())
                                         .selectPrepared();
       Optional<RoomTypePriceDescriber> roomtype = null;
        if (rs.next()) {
           roomtype = Optional.of(new RoomTypePriceDescriber(
                           rs.getString(1), Additive.ofValue(rs.getDouble(2)), 
                                               Percentage.ofValue(rs.getDouble(3)), rs.getInt(4)));
       }
        rs.close();
        manager.closePreparedStmt();

        return (roomtype == null ? Optional.empty() : roomtype);
    }

    @Override
    public Optional<Set<RoomTypePriceDescriber>> getTypesOfRoom() throws SQLException { 
        String query = "SELECT descrizione,prezzo,prezzoAggiuntivo,maxPosti FROM TipoCamera";
        Set<RoomTypePriceDescriber> types = new HashSet<>();
        ResultSet rs;
        rs = manager.createQuery().selectNotPrepared(query);

        while (rs.next()) {
            types.add(new RoomTypePriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)), Percentage.ofValue(rs.getDouble(3)), rs.getInt(4)));
        }
        rs.close();
        manager.closeStmt();

        return (types.isEmpty() ? Optional.empty() : Optional.of(Collections.unmodifiableSet(types)));
    }

}
