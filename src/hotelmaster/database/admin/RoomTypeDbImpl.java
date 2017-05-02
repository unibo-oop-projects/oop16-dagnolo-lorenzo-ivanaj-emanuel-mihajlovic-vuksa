package hotelmaster.database.admin;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.utility.numbers.Percentage;

/**
 * Types of Room within the Database.
 */
public class RoomTypeDbImpl extends QueryManagementImpl implements RoomTypeDB {

    RoomTypeDbImpl() {
        super();
    }

    @Override
    public void createTypeOfRoom(final RoomTypePriceDescriber type) throws SQLException {
       String query = "INSERT INTO TipoCamera (idTipo, prezzo, descrizione, maxPosti) VALUES (?,?,?,?)";
     /* prepareQuery(query).price(2, type.getPrice().getValue())  TODO a method to be defined  in class RoomTypePriceDescriber that returns a double value 
                     .description(3, type.getDescription())
                     .intValue(4, type.getMaxPeople()) /* TODO a method to be defined  in class RoomTypePriceDescriber that returns the max number of people for that type of room 
                     .update();
     */
    }

    @Override
    public void removeTypeOfRoom(final RoomTypePriceDescriber type) throws SQLException {
        String query = "DELETE FROM TipoCamera WHERE descrizione = ?";
        prepareQuery(query).description(1, type.getDescription()).delete();
    }

    @Override
    public List<RoomTypePriceDescriber> getTypesOfRoom() throws SQLException { 
        String query = "SELECT descrizione,prezzo,maxPosti FROM TipoCamera";
        List<RoomTypePriceDescriber> extras = new ArrayList<>();
        ResultSet rs;
        rs = createQuery().selectNotPrepared(query);

        while (rs.next()) {
            /* TODO to be defined this constructor
               extras.add(new RoomTypePriceDescriber(rs.getString(1), rs.getDouble(2), rs.getInt(3)); 
            */
        }
        rs.close();
        return extras;
    }

    @Override
    public void modifyPriceTypeOfRoom(final Percentage perc) throws SQLException {
        String query = "UPDATE TipoCamera SET prezzo = prezzo * ? ";
        /*
        prepareQuery(query).price(1, perc.getValue()) TODO define a method in class Percentage that returns the value of the percentage
                      .update();
         */
    }
}
