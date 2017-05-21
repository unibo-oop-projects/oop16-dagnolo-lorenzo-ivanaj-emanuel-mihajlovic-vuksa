package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.PriceDescriberRemovalException;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.StayTypePriceDescriber;

/**
 * Manages the operations with the types of stay (administrator level).
 */
public class StayType extends BasicPriceDescriberOperation<StayTypePriceDescriber>{

    private final QueryManager manager;
    /**
     * 
     */
    public StayType() { 
        this.manager = new QueryManagerImpl();
    }

    @Override
    public void create(final StayTypePriceDescriber stay) throws IllegalArgumentException {
        String query = "INSERT INTO Pensione (descrizione, prezzo) VALUES (?,?)";
        try {
            manager.prepareQuery(query).string(1, stay.getDescription())
                               .price(2, stay.getPrice().getValue())
                               .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The stay type already exists", e);
        }
    }

    @Override
    public void removeType(final StayTypePriceDescriber type) throws PriceDescriberRemovalException {
        this.remove(type, "Pensione");
    }

    @Override
    public void modifyPrice(final StayTypePriceDescriber type) {
        this.modify(type, "Pensione");
    }

}
