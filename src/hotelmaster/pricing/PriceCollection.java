package hotelmaster.pricing;

import hotelmaster.structure.SettableHotelCollection;
import hotelmaster.utility.collections.TypeSetMap;

/**
 * A manager for a number of prices which allows setting a price's value.
 */
public interface PriceCollection extends SettableHotelCollection<PriceDescriber>, TypeSetMap<PriceDescriber> {

    /**
     * Creates a new PriceManager.
     * 
     * @return the new instance
     */
    static PriceCollection create() {
        return new PriceCollectionImpl();
    }
}
