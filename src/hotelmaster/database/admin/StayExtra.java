package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.PriceDescriberRemovalException;
import hotelmaster.pricing.StayExtraPriceDescriber;

/**
 * Manages the operations with the types of stay extra (administrator level).
 */
public class StayExtra extends BasicPriceDescriberOperation<StayExtraPriceDescriber> {

    private final QueryManager manager;
    /**
     * 
     */
    public StayExtra() {
        this.manager = new QueryManagerImpl();
    }

    @Override
    public void create(final StayExtraPriceDescriber extra) throws IllegalArgumentException {
        String query = "INSERT INTO Supplemento (descrizione, prezzo, aPersona) VALUES (?,?,?)";
        try {
            manager.prepareQuery(query).string(1, extra.getDescription())
                               .price(2, extra.getPrice().getValue())
                               .integer(3, extra.isPerPerson() ? 1 : 0)
                               .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The stay extra already exists", e);
        }
    }

    @Override
    public void removeType(final StayExtraPriceDescriber extra) throws PriceDescriberRemovalException {
       this.remove(extra, "Supplemento");
    }

    @Override
    public void modifyPrice(final StayExtraPriceDescriber extra)  {
        this.modify(extra, "Supplemento");
    }

}
