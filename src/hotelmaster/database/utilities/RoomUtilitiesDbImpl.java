package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.structure.Room;

/**
 * Utilities for the rooms.
 */
public class RoomUtilitiesDbImpl implements RoomUtilitiesDB {

    /**
     * 
     */
    public RoomUtilitiesDbImpl() { }

    private final QueryManagement manager = new QueryManagementImpl();

    @Override
    public Optional<Room> getRoom(final Room r) throws SQLException {
        String query = "SELECT numero, piano, TipoCamera.descrizione AS tipologia, ExtraCamera.descrizione AS extra" 
                + "FROM Camera, TipoCamera, ExtraCamera, CameraSupplemento" 
                + "WHERE Camera.codTipo = TipoCamera.idTipo AND ExtraCamera.idExtra = CameraSupplemento.codExtra" 
                + "AND Camera.numero = CameraSupplemento.codCamera And Camera.piano = CameraSupplemento.codPiano" 
                + "AND Camera.numero = ? AND Camera.piano = ?";
        ResultSet rs = manager.prepareQuery(query)
                .intValue(1, r.getID().getNumberOnFloor())
                .intValue(2, r.getID().getFloor())
                .selectPrepared();
        Room room = null;

        while (rs.next()) {
            //TODO define a method that instances a new Room
        }

        return Optional.of(room);

    }
}
