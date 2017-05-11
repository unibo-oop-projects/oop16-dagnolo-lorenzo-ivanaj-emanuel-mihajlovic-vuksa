package hotelmaster.database.secretary;

import java.sql.SQLException;
import java.time.LocalDate;

import hotelmaster.db.controller.QueryManagement;
import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.exceptions.GuestException;

/**
 * Manages the operations with guests (secretary level).
 */
public class GuestDbImpl implements GuestDB {
    private final QueryManagement manager;

    /**
     * 
     */
    public GuestDbImpl() {
        this.manager = new QueryManagementImpl();
    }

    @Override
    public void insertGuest(final String docum, final String name, final LocalDate birth, final String res, final String type) throws GuestException {
        final String query = "INSERT INTO Cliente(idDocumento, nominativo, dataNascita, residenza, "
                + "codTipoDocumento) VALUES (?,?,?,?, (SELECT idTipoDoc FROM TipoDocumento WHERE descrizione = ?))";
        try {
            manager.prepareQuery(query).description(1, docum)
                                       .description(2, name)
                                       .date(3, birth)
                                       .description(4, res)
                                       .description(5, type)
                                       .update();
        } catch (SQLException e) {
            throw new GuestException("This guest already exists", e);
        }

    }

    @Override
    public void updateDocument(final String oldDocument, final String newDocument, final String typeofDocument) throws GuestException {
        final String query = "UPDATE Cliente SET idDocumento = ?, codTipoDocumento = "
                            + "(SELECT idTipoDoc FROM TipoDocumento WHERE descrizione = ?) "
                            + "WHERE idDocumento = ?";
        try {
            manager.prepareQuery(query).description(1, newDocument)
                                       .description(2, typeofDocument)
                                       .description(3, oldDocument)
                                       .update();
        } catch (SQLException e) {
            throw new GuestException("This document already exists", e);
        }

    }

    @Override
    public void removeGuest(final String document) throws GuestException  {
        final String query = "DELETE FROM Cliente WHERE idDocumento = ?";
        try {
            manager.prepareQuery(query).description(1, document);
        } catch (SQLException e) {
            throw new GuestException("This guest cannot be removed", e);
        }
    }
}
