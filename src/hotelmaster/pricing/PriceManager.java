package hotelmaster.pricing;

import hotelmaster.utility.collections.TriggeringTypeSetMap;

/**
 * A manager for a number of prices which allows setting a price's value.
 */
public interface PriceManager extends TriggeringTypeSetMap<PriceDescriber> {
    /**
     * Sets a price's value to a certain amount, if it exists in this
     * {@link PriceManager}.
     * 
     * @param price
     *            the price to be modified
     * @param value
     *            the new value
     * @throws IllegalArgumentException
     *             your price is in another PriceManager
     */
    void setPriceValue(PriceDescriber price, double value) throws IllegalArgumentException;

    /**
     * Creates a new PriceManager.
     * 
     * @return the new instance
     */
    static PriceManager create() {
        return new PriceManagerImpl();
    }
}
