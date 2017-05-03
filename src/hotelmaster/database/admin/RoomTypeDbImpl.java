package hotelmaster.database.admin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hotelmaster.db.controller.DatabaseConnection;
import hotelmaster.db.controller.DatabaseConnectionImpl;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.utility.numbers.Additive;
import hotelmaster.utility.numbers.Percentage;
import java.util.Optional;

/**
 * Types of Room within the Database.
 */
public class RoomTypeDbImpl extends QueryManagementImpl implements RoomTypeDB {

    RoomTypeDbImpl() {
        super();
    }

    @Override
    public void createTypeOfRoom(final RoomTypePriceDescriber type) throws SQLException {
       String query = "INSERT INTO TipoCamera (idTipo, prezzo, descrizione, maxPosti,prezzoAggiuntivo) VALUES (?,?,?,?,?)";
     prepareQuery(query).price(2, type.getPrice().getValue()) 
                     .description(3, type.getDescription())
                     .intValue(4, type.getMaxPeople()) 
                     .price(5, type.getMissingPrice().getValue())
                     .update();
    }

    @Override
    public void removeTypeOfRoom(final String description) throws SQLException {
        String query = "DELETE FROM TipoCamera WHERE descrizione = ?";
        prepareQuery(query).description(1, description).delete();
    }

    @Override
    public Optional<List<RoomTypePriceDescriber>> getTypesOfRoom() throws SQLException { 
        String query = "SELECT descrizione,prezzo,maxPosti,prezzoAggiuntivo FROM TipoCamera";
        List<RoomTypePriceDescriber> types = new ArrayList<>();
        ResultSet rs;
        rs = createQuery().selectNotPrepared(query);

        while (rs.next()) {
            types.add(new RoomTypePriceDescriber(rs.getString(1), 
                                        Additive.ofValue(rs.getDouble(2)),  
                                                Percentage.ofValue(rs.getDouble(3)), rs.getInt(4)));
        }
        rs.close();
        return (types.isEmpty() ? Optional.empty() : Optional.of(types));
    }

    @Override
    public void modifyAllPrices(final Percentage perc) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = prezzo * ? ";
        prepareQuery(query).price(1, perc.getValue()) 
                           .update();
    }

    @Override
    public Optional<RoomTypePriceDescriber> getRoomType(final String description) throws SQLException {
       String query = "SELECT descrizione,prezzo, prezzoAggiuntivo,maxPosti FROM TipoCamera WHERE descrizione = ?";
       ResultSet rs = prepareQuery(query).description(1, description)
                                         .selectPrepared();
       Optional<RoomTypePriceDescriber> type = null;
        while (rs.next()) {
           type = Optional.of(new RoomTypePriceDescriber(
                           rs.getString(1), Additive.ofValue(rs.getDouble(2)), 
                                               Percentage.ofValue(rs.getDouble(3)), rs.getInt(4)));
       }
        rs.close();
        closePreparedStmt();

        return (type == null ? Optional.empty() : type);
    }
}
