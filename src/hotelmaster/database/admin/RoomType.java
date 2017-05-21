package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.PriceDescriberRemovalException;
import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * Manages the operations with room types (administrator level).
 */
public class RoomType extends BasicPriceDescriberOperation<RoomTypePriceDescriber> {

    private final QueryManager manager;
    /**
     * 
     */
    RoomType() {
        this.manager = new QueryManagerImpl();
    }

    @Override
    public void create(final RoomTypePriceDescriber type) throws IllegalArgumentException {
        String query = "INSERT INTO TipoCamera (prezzo, descrizione, maxPosti,prezzoAggiuntivo) VALUES (?,?,?,?)";
        try {
            manager.prepareQuery(query).price(1, type.getPrice().getValue()) 
            .string(2, type.getDescription())
            .integer(3, type.getMaxPeople()) 
            .price(4, type.getMissingPrice().getValue())
            .update();
        } catch (SQLException e) {
            throw new IllegalArgumentException("The type of room already exists", e);
        }
    }

    @Override
    public void removeType(final RoomTypePriceDescriber type) throws PriceDescriberRemovalException {
        this.remove(type, "TipoCamera");
    }

    @Override
    public void modifyPrice(final RoomTypePriceDescriber type) {
        this.modify(type, "TipoCamera");
    }

}
