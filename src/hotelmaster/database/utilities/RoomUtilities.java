package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.structure.ModifiableRoom;
import hotelmaster.structure.Room;
import hotelmaster.utility.numbers.Product;
import hotelmaster.utility.numbers.Sum;

/**
 * Utilities for the rooms.
 */
public class RoomUtilities extends Utility<Room> {

    private final QueryManager manager;
    /**
     * 
     */
    public RoomUtilities() {
        this.manager = new QueryManagerImpl();
    }

    @Override
    public Set<Room> getAll() throws SQLException {
        final String query = "SELECT numero, piano, TipoCamera.descrizione, TipoCamera.prezzo, "
                                                         + "TipoCamera.maxPosti, TipoCamera.prezzoAggiuntivo " 
                           + "FROM Camera, TipoCamera " 
                           + "WHERE Camera.codTipo = TipoCamera.idTipo";

        ResultSet rs = manager.createQuery().selectNotPrepared(query);

        Set<Room> rooms = new HashSet<>();
        Set<RoomExtraPriceDescriber> extras = null;

        while (rs.next()) {
            ModifiableRoom newRoom = ModifiableRoom.create(rs.getInt(2), rs.getInt(1));
            newRoom.setType(new RoomTypePriceDescriber(rs.getString(3), 
                                          Sum.ofValue(rs.getDouble(4)),
                                               Product.ofValue(rs.getDouble(6)),
                                                                        rs.getInt(5)));
            extras = this.getExtras(newRoom.getID().getNumberOnFloor(), newRoom.getID().getFloor());
            for (RoomExtraPriceDescriber room : extras) {
                newRoom.getExtras().add(room);
            }
            rooms.add(newRoom);
        }
        rs.close();
        manager.close();
 
        return (rooms.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(rooms));

    }
    /**
     * Get all the extras associated with a certain room
     * @param room the room identified by number on floor - number of its floor
     * @return a {@link Set} of {@link RoomExtraPriceDescriber}
     * @throws SQLException if a database access error occurs
     */

    private Set<RoomExtraPriceDescriber> getExtras(final int number, final int floor) throws SQLException {
        final String query = "SELECT ExtraCamera.descrizione, ExtraCamera.prezzo "
                           + "FROM Camera, ExtraCamera, CameraSupplemento " 
                           + "WHERE ExtraCamera.idExtra = CameraSupplemento.codExtra "
                           + "AND Camera.numero = CameraSupplemento.codCamera "
                           + "AND Camera.piano = CameraSupplemento.codPiano "
                           + "AND numero = ? "
                           + "AND piano = ?";
        final ResultSet rs = manager.prepareQuery(query).integer(1, number)
                                                  .integer(2, floor)
                                                  .selectPrepared();
        Set<RoomExtraPriceDescriber> extras = new HashSet<>();
        while (rs.next()) {
            extras.add(new RoomExtraPriceDescriber(rs.getString(1), Sum.ofValue(rs.getDouble(2))));
        }
        rs.close();
        manager.close();

        return (extras.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(extras));
    }
}
