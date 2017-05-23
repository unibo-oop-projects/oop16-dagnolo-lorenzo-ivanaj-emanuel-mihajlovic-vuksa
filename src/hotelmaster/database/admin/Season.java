package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.PriceDescriberRemovalException;
import hotelmaster.pricing.SeasonPriceDescriber;
/**
 * Manages the seasons (admin level).
 *
 */
public class Season extends BasicPriceDescriberOperation<SeasonPriceDescriber> {

    private final QueryManager manager;
    /**
     * 
     */
    public Season() {
        this.manager = new QueryManagerImpl();
    }

    @Override
    void create(final SeasonPriceDescriber t) throws IllegalArgumentException {
        final String query = "INSERT INTO Stagione (descrizione, dataInizio, dataFine, prezzo) VALUES " + "(?,?,?,?)";
        try {
            manager.prepareQuery(query).string(1, t.getDescription())
                                       .date(2, t.getPeriod().getBeginning())
                                       .date(3, t.getPeriod().getEnd())
                                       .price(4, t.getPrice().getValue())
                                       .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("This season cannot be created", e);
        }
    }

    @Override
    void modifyPrice(final SeasonPriceDescriber t) {
        this.modify(t, "Stagione");
    }

    @Override
    void removeType(final SeasonPriceDescriber t) throws PriceDescriberRemovalException {
        this.remove(t, "Stagione");
    }

}
