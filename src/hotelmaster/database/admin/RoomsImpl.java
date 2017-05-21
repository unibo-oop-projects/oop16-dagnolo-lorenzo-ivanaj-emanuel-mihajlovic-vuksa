package hotelmaster.database.admin;


import java.sql.SQLException;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.structure.Room;
import hotelmaster.pricing.RoomExtraPriceDescriber;
/**
 * Manages the operations on the rooms (administrator level).
 */
public class RoomsImpl implements Rooms {

    private final QueryManager manager;
    /**
     * 
     */
    public RoomsImpl() { 
        this.manager = new QueryManagerImpl();
    }

    @Override
    public void createRoom(final Room r) throws IllegalArgumentException, RoomRemovalException {
        String query = "INSERT INTO Camera (numero, piano, codTipo) VALUES (?,?,"
                                                                      + "(SELECT idTipo"
                                                                      + "FROM TipoCamera"
                                                                      + "WHERE descrizione = ?"
                                                                      + ")"
                        + ")";
        try {
            manager.prepareQuery(query).integer(1, r.getID().getNumberOnFloor())
                               .integer(2, r.getID().getFloor())
                               .string(3, r.getType().getDescription())
                               .update();
        } catch (SQLException e) {
           throw new IllegalArgumentException("The room already exixsts", e);
        }

        for (RoomExtraPriceDescriber tp : r.getExtrasView()) {
                this.addExtra(r, tp);
        }
    }

    @Override
    public void modifyTypeOfRoom(final Room r) throws SQLException {
        String query = "UPDATE Camera SET codTipo = ("
                                               + "SELECT idTipo"
                                               + "FROM TipoCamera"
                                               + "WHERE descrizione = ?"
                                               + ")"
                       + " WHERE numero = ? AND piano = ?";
        manager.prepareQuery(query).string(1, r.getType().getDescription())
                                   .integer(2, r.getID().getNumberOnFloor())
                                   .integer(3, r.getID().getFloor())
                                   .update();
    }

    @Override
    public void addExtra(final Room r, final RoomExtraPriceDescriber extra) throws IllegalArgumentException {
        String query = "INSERT INTO CameraSupplemento (codCamera, codPiano, codExtra) VALUES (?,?,"
                                                                            + "(SELECT idExtra "
                                                                            + "FROM ExtraCamera "
                                                                            + "WHERE descrizione = ?)"

                       + ")";
        try {
            manager.prepareQuery(query).integer(1, r.getID().getNumberOnFloor())
                                       .integer(2, r.getID().getFloor())
                                       .string(3, extra.getDescription())
                                       .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The extra is already associated with the room", e);
        }
    }
    @Override
    public void removeExtra(final Room r, final RoomExtraPriceDescriber extra) throws RoomRemovalException {
        String query = "DELETE FROM CameraSupplemento WHERE codCamera = ? AND codPiano = ? AND codExtra = "
                                                                                             + "(SELECT idExtra "
                                                                                             + "FROM ExtraCamera "
                                                                                             + "WHERE descrizione = ?"
                                                                                             + ")";
        try {
            manager.prepareQuery(query).integer(1, r.getID().getNumberOnFloor())
                                       .integer(2, r.getID().getFloor())
                                       .string(3, extra.getDescription())
                                       .delete();
        } catch (SQLException e) {
            throw new RoomRemovalException("This extra cannot be removed from the room", e);
        }
    }

    @Override
    public void removeRoom(final Room r) throws RoomRemovalException {
        String query = "DELETE FROM Camera WHERE numero = ? AND piano = ?";
        try {
            manager.prepareQuery(query).integer(1, r.getID().getNumberOnFloor())
                                        .integer(2, r.getID().getFloor())
                                        .delete();
        } catch (SQLException e) {
           throw new RoomRemovalException("This room cannot be removed", e);
        } 
    }

} 
