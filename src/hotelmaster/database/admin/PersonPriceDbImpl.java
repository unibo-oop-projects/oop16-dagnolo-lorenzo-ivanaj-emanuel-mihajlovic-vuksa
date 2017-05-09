package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagementImpl;
import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.pricing.Additive;

/**
 * Manages the operations with person prices (administrator level).
 */
public class PersonPriceDbImpl implements PersonPriceDB {
    /**
     * 
     */
    public PersonPriceDbImpl() { }

    private final QueryManagementImpl manager = new QueryManagementImpl();

    @Override
    public void createPersonPrice(final PersonPriceDescriber person) throws SQLException {
        String query = "INSERT INTO TipoPersona(descrizione, prezzo) VALUES (?,?)";
        manager.prepareQuery(query)
               .description(1, person.getDescription())
               .price(2, person.getPrice().getValue())
               .update();
    }

    @Override
    public void modifyPersonPrice(final PersonPriceDescriber person, final Additive newPrice) throws SQLException {
        String query = "UPDATE TipoPersona SET prezzo = ? WHERE descrizione = ?";
        manager.prepareQuery(query)
               .price(1, newPrice.getValue())
               .description(2, person.getDescription())
               .update();
    }

    @Override
    public void removePersonPrice(final PersonPriceDescriber person) throws SQLException {
        String query = "DELETE FROM TipoPersona WHERE descrizione = ?";
        manager.prepareQuery(query)
                .description(1, person.getDescription())
                .delete();
    }

}
