package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.db.controller.QueryManager;
import hotelmaster.db.controller.QueryManagerImpl;
import hotelmaster.exceptions.PriceDescriberRemovalException;
import hotelmaster.pricing.PriceDescriber;
/**
 * Basic generic class for utilities.
 * @param <T> the type 
 */
public abstract class BasicPriceDescriberOperation<T extends PriceDescriber> {

    private final QueryManager manager = new QueryManagerImpl();
    /**
     * Create a new {@link PriceDescriber}.
     * @param t the price describer to be created 
     */
    abstract void create(T t);

    /**
     * Remove a certain price describer from the database.
     * @param type the price describer object mapped with the database
     * @param tableName the table name mapped with this price describer
     * @throws PriceDescriberRemovalException if this price describer cannot be removed
     */
    protected void remove(final T type, final String tableName) throws PriceDescriberRemovalException {
        final String query = "DELETE FROM " + tableName + " WHERE descrizione = ?";
        try {
            manager.prepareQuery(query)
                    .string(1, type.getDescription())
                    .delete();
        } catch (SQLException e) {
            throw new PriceDescriberRemovalException("The person price cannot be removed", e);
        }
    }
    /**
     * Modify a price describer.
     * @param type the price describer
     * @param tableName the name of the table mapped with this price describer
     */
    void modify(final T type, final String tableName) {
        final String query = "UPDATE " + tableName + " SET prezzo = ? WHERE descrizione = ?";
        try {
            manager.prepareQuery(query)
                   .price(1, type.getPrice().getValue())
                   .string(2, type.getDescription())
                   .update();
        } catch (SQLException e) {
            e.getMessage();
        }
    }
    /**
     * Modify a price describer.
     * @param t the price describer
     */
    abstract void modifyPrice(T t);

    /**
     * Remove a certain price describer
     * @param t the price describer to be removed
     * @throws PriceDescriberRemovalException if this type cannot be removed
     */
    abstract void removeType(T t) throws PriceDescriberRemovalException;
}
