package hotelmaster.database.admin;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.structure.Room;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
/**
 * Manages the Rooms within the database.
 */
public class RoomDbImpl implements RoomDB {

    /**
     * 
     */
    public RoomDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public void createRoom(final Room r) throws SQLException {
        String query = "INSERT INTO Camera (numero, piano, codTipo) VALUES (?,?,?)";
        manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                           .intValue(2, r.getID().getFloor())
                           .intValue(3, new RoomTypeDbImpl().getID(r.getType()))
                           .update();
        for (RoomExtraPriceDescriber tp : r.getExtras()) {
            this.addExtra(r, tp);
        }
    }

    @Override
    public void modifyTypeOfRoom(final RoomTypePriceDescriber type, final Room r) throws SQLException {
        String query = "UPDATE Camera SET codTipo = ? WHERE numero = ? AND piano = ?";
        manager.prepareQuery(query).intValue(1, new RoomTypeDbImpl().getID(type))
                           .intValue(2, r.getID().getNumberOnFloor())
                           .intValue(3, r.getID().getFloor())
                           .update();
    }

    @Override
    public void addExtra(final Room r, final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "INSERT INTO CameraSupplemento (codCamera, codExtra) VALUES (?,?)";
        manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                            .intValue(2, new RoomExtraDbImpl().getID(extra))
                            .update();
    }

    void removeExtra(final Room r, final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "DELETE FROM CameraSupplemento WHERE codCamera = ? AND codExtra = ?";
        manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                           .intValue(2, new RoomExtraDbImpl().getID(extra))
                           .delete();
    }

    @Override
    public void removeRoom(final Room r) throws SQLException {
        String query = "DELETE FROM Camera WHERE numero = ? AND piano = ?";
        manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                           .intValue(2, r.getID().getFloor())
                           .delete(); 
    }
    @Override

    public Optional<Room> getRoom(final Room r) throws SQLException {
       String query = "SELECT numero, piano, TipoCamera.descrizione AS tipologia, ExtraCamera.descrizione AS extra" 
                                + "FROM Camera, TipoCamera, ExtraCamera, CameraSupplemento" 
                                        + "WHERE Camera.codTipo = TipoCamera.idTipo AND ExtraCamera.idExtra = CameraSupplemento.codExtra" 
                                                        + "AND Camera.numero = CameraSupplemento.codCamera And Camera.piano = CameraSupplemento.codPiano" 
                                                               + "AND Camera.numero = ? AND Camera.piano = ?";
       ResultSet rs = manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                                         .intValue(2, r.getID().getFloor())
                                         .selectPrepared();
       Room room = null;

       while (rs.next()) {
           //TODO define a method that instances a new Room
       }

       return Optional.of(room);

    }
} 
