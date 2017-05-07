package hotelmaster.database.admin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.pricing.Additive;
import hotelmaster.pricing.Percentage;
import java.util.Optional;
import java.util.Set;

/**
 * Types of Room within the Database.
 */
public class RoomTypeDbImpl extends QueryManagementImpl implements RoomTypeDB {

    RoomTypeDbImpl() {
        super();
    }

    @Override
    public int getID(final RoomTypePriceDescriber rm) throws SQLException {
        String typequery = "SELECT idTipo FROM TipoCamera WHERE descrizione = ?";
        ResultSet rs = prepareQuery(typequery).description(1, rm.getDescription()).selectPrepared();
        int value = rs.getInt(1);
        rs.close();
        closePreparedStmt();

        return value;
    }

    @Override
    public void createTypeOfRoom(final RoomTypePriceDescriber type) throws SQLException {
       String query = "INSERT INTO TipoCamera (prezzo, descrizione, maxPosti,prezzoAggiuntivo) VALUES (?,?,?,?)";
       prepareQuery(query).price(1, type.getPrice().getValue()) 
                          .description(2, type.getDescription())
                          .intValue(3, type.getMaxPeople()) 
                          .price(4, type.getMissingPrice().getValue())
                          .update();
    }

    @Override
    public void removeTypeOfRoom(final RoomTypePriceDescriber type) throws SQLException {
        String query = "DELETE FROM TipoCamera WHERE descrizione = ?";
        prepareQuery(query).description(1, type.getDescription())
                           .delete();
    }

    @Override
    public Optional<Set<RoomTypePriceDescriber>> getTypesOfRoom() throws SQLException { 
        String query = "SELECT descrizione,prezzo,prezzoAggiuntivo,maxPosti FROM TipoCamera";
        Set<RoomTypePriceDescriber> types = new HashSet<>();
        ResultSet rs;
        rs = createQuery().selectNotPrepared(query);

        while (rs.next()) {
            types.add(new RoomTypePriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)), Percentage.ofValue(rs.getDouble(3)), rs.getInt(4)));
        }
        rs.close();
        closeStmt();

        return (types.isEmpty() ? Optional.empty() : Optional.of(Collections.unmodifiableSet(types)));
    }

    @Override
    public void modifyAllPrices(final Percentage perc) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = prezzo * ? ";
        prepareQuery(query).price(1, perc.getValue()) 
                           .update();
    }

    @Override
    public void modifyPrice(final RoomTypePriceDescriber type, final Additive newPrice) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = ? WHERE descrizione = ?";
        prepareQuery(query).price(1, newPrice.getValue())
                           .description(2, type.getDescription())
                           .update();
    }

    @Override
    public Optional<RoomTypePriceDescriber> getRoomType(final RoomTypePriceDescriber type) throws SQLException {
       String query = "SELECT descrizione,prezzo, prezzoAggiuntivo,maxPosti FROM TipoCamera WHERE descrizione = ?";
       ResultSet rs = prepareQuery(query).description(1, type.getDescription())
                                         .selectPrepared();
       Optional<RoomTypePriceDescriber> roomtype = null;
        if (rs.next()) {
           roomtype = Optional.of(new RoomTypePriceDescriber(
                           rs.getString(1), Additive.ofValue(rs.getDouble(2)), 
                                               Percentage.ofValue(rs.getDouble(3)), rs.getInt(4)));
       }
        rs.close();
        closePreparedStmt();

        return (roomtype == null ? Optional.empty() : roomtype);
    }
}
