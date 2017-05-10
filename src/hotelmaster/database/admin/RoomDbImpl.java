package hotelmaster.database.admin;


import java.sql.SQLException;

import hotelmaster.database.utilities.RoomExtraUtilitiesDbImpl;
import hotelmaster.database.utilities.RoomTypeUtilitiesDbImpl;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.structure.Room;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
/**
 * Manages the operations on the rooms (administrator level).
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
                           .intValue(3, new RoomTypeUtilitiesDbImpl().getID(r.getType()))
                           .update();
        for (RoomExtraPriceDescriber tp : r.getExtras()) {
            this.addExtra(r, tp);
        }
    }

    @Override
    public void modifyTypeOfRoom(final RoomTypePriceDescriber type, final Room r) throws SQLException {
        String query = "UPDATE Camera SET codTipo = ? WHERE numero = ? AND piano = ?";
        manager.prepareQuery(query).intValue(1, new RoomTypeUtilitiesDbImpl().getID(type))
                           .intValue(2, r.getID().getNumberOnFloor())
                           .intValue(3, r.getID().getFloor())
                           .update();
    }

    @Override
    public void addExtra(final Room r, final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "INSERT INTO CameraSupplemento (codCamera, codExtra) VALUES (?,?)";
        manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                            .intValue(2, new RoomExtraUtilitiesDbImpl().getID(extra))
                            .update();
    }

    void removeExtra(final Room r, final RoomExtraPriceDescriber extra) throws SQLException {
        String query = "DELETE FROM CameraSupplemento WHERE codCamera = ? AND codExtra = ?";
        manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                           .intValue(2, new RoomExtraUtilitiesDbImpl().getID(extra))
                           .delete();
    }

    @Override
    public void removeRoom(final Room r) throws SQLException {
        String query = "DELETE FROM Camera WHERE numero = ? AND piano = ?";
        manager.prepareQuery(query).intValue(1, r.getID().getNumberOnFloor())
                           .intValue(2, r.getID().getFloor())
                           .delete(); 
    }

} 
