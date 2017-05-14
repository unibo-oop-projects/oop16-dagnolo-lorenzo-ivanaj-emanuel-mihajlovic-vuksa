package hotelmaster.database.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.structure.Room;

/**
 * Utilities for the rooms.
 */
public class RoomUtilitiesDbImpl implements RoomUtilitiesDB {

    private final QueryManagement manager;
    /**
     * 
     */
    public RoomUtilitiesDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public Set<Room> getRooms() throws SQLException {
        String query = "SELECT numero, piano, TipoCamera.descrizione AS tipologia, ExtraCamera.descrizione AS extra " 
                + "FROM Camera, TipoCamera, ExtraCamera, CameraSupplemento " 
                + "WHERE Camera.codTipo = TipoCamera.idTipo AND ExtraCamera.idExtra = CameraSupplemento.codExtra " 
                + "AND Camera.numero = CameraSupplemento.codCamera And Camera.piano = CameraSupplemento.codPiano";
        ResultSet rs = manager.createQuery().selectNotPrepared(query);

        Set<Room> rooms = new HashSet<>();

        while (rs.next()) {
            //TODO define a method that instances a new Room
        }

        return (rooms.isEmpty() ? Collections.emptySet() : Collections.unmodifiableSet(rooms));

    }
}
