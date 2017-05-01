package hotelmaster.database.admin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.utility.numbers.Additive;

/**
 * Manages the extras of a room within the database.
 */
public class RoomExtraDbImpl extends QueryManagementImpl implements RoomExtraDB  {

    @Override
    public void createRoomExtra(final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "INSERT INTO ExtraCamera (idExtra, descrizione, prezzo) VALUES (?,?,?)";
        prepareQuery(query).description(2, extra.getDescription())
                           .price(3, extra.getPrice().applyTo(0))
                           .update();
    }

    @Override
    public void removeRoomExtra(final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "DELETE FROM ExtraCamera WHERE descrizione = ?";
        prepareQuery(query).description(1, extra.getDescription()).delete();
    }

    @Override
    public List<RoomExtraPriceDescriber> getRoomExtras() throws SQLException { 
        String query = "SELECT descrizione,prezzo FROM ExtraCamera";
        List<RoomExtraPriceDescriber> extras = new ArrayList<>();
        ResultSet rs = createQuery().selectNotPrepared(query);

        while (rs.next()) {
            extras.add(new RoomExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)))); 
        }
        rs.close();

        return extras;
    }

    @Override
    public void modifyPriceOfRoomExtra(final RoomExtraPriceDescriber extra, final Additive newPrice) throws SQLException {
        String query = "UPDATE ExtraCamera SET prezzo = ? WHERE descrizione = ? ";
        prepareQuery(query).price(1, newPrice.applyTo(0))
                           .description(2, extra.getDescription())
                           .update();
    }

    @Override
    public RoomExtraPriceDescriber getExtraByDescription(final String description) throws SQLException {
        String query = "SELECT descrizione,prezzo FROM ExtraCamera WHERE descrizione = ?";
        ResultSet rs = prepareQuery(query).description(1, description).selectPrepared(query);

        return new RoomExtraPriceDescriber(rs.getString(1), Additive.ofValue(rs.getDouble(2)));
    }

}
