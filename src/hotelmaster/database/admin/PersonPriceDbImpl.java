package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.exceptions.PersonPriceRemovalException;
import hotelmaster.pricing.PersonPriceDescriber;

/**
 * Manages the operations with person prices (administrator level).
 */
public class PersonPriceDbImpl implements PersonPriceDB {

    private final QueryManagementImpl manager;

    /**
     * 
     */
    public PersonPriceDbImpl() { 
        this.manager = new QueryManagementImpl();
    }

    @Override
    public void createPersonPrice(final PersonPriceDescriber person) throws IllegalArgumentException {
        String query = "INSERT INTO TipoPersona(descrizione, prezzo) VALUES (?,?)";
        try {
            manager.prepareQuery(query)
                   .description(1, person.getDescription())
                   .price(2, person.getPrice().getValue())
                   .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("This person price already exists", e);
        }
    }

    @Override
    public void modifyPersonPrice(final PersonPriceDescriber person) throws SQLException {
        String query = "UPDATE TipoPersona SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query)
               .price(1, person.getPrice().getValue())
               .description(2, person.getDescription())
               .update();
    }

    @Override
    public void removePersonPrice(final PersonPriceDescriber person) throws PersonPriceRemovalException {
        String query = "DELETE FROM TipoPersona WHERE descrizione = ?";
        try {
            manager.prepareQuery(query)
                    .description(1, person.getDescription())
                    .delete();
        } catch (SQLException e) {
            throw new PersonPriceRemovalException("The person price cannot be removed", e);
        }
    }

}
