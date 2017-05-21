package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.PriceDescriberRemovalException;
import hotelmaster.pricing.RoomExtraPriceDescriber;

/**
 * Manages the operations on room extras (administrator level).
 */
public class RoomExtra extends BasicPriceDescriberOperation<RoomExtraPriceDescriber> {

    private final QueryManager manager;
    /**
     * 
     */
    public RoomExtra() {
        this.manager = new QueryManagerImpl();
    }

    @Override
    public void create(final RoomExtraPriceDescriber extra) throws IllegalArgumentException {
        String query = "INSERT INTO ExtraCamera (descrizione, prezzo) VALUES (?,?)";
        try {
            manager.prepareQuery(query).string(1, extra.getDescription())
                                       .price(2, extra.getPrice().getValue())
                                       .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The extra already exists", e);
        }
    }

    @Override
    public void removeType(final RoomExtraPriceDescriber extra) throws PriceDescriberRemovalException {
       this.remove(extra, "ExtraCamera");
    }

    @Override
    public void modifyPrice(final RoomExtraPriceDescriber extra) {
        this.modify(extra, "ExtraCamera");
    }

}
