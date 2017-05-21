package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.PriceDescriberRemovalException;
import hotelmaster.pricing.PersonPriceDescriber;

/**
 * Manages the operations with person prices (administrator level).
 */
public class PersonPrice extends BasicPriceDescriberOperation<PersonPriceDescriber> {

    private final QueryManagerImpl manager;

    /**
     * 
     */
    public PersonPrice() { 
        this.manager = new QueryManagerImpl();
    }

    @Override
    public void create(final PersonPriceDescriber person) throws IllegalArgumentException {
        String query = "INSERT INTO TipoPersona(descrizione, prezzo) VALUES (?,?)";
        try {
            manager.prepareQuery(query)
                   .string(1, person.getDescription())
                   .price(2, person.getPrice().getValue())
                   .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("This person price already exists", e);
        }
    }

    @Override
    public void modifyPrice(final PersonPriceDescriber person) {
        this.modify(person, "TipoPersona");
    }

    @Override
    public void removeType(final PersonPriceDescriber person) throws PriceDescriberRemovalException  {
        this.remove(person, "TipoPersona");

}
}
