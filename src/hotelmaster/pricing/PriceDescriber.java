package hotelmaster.pricing;

import hotelmaster.utility.numbers.Price;

/**
 * The base class describing a price. This class should never be instanced,
 * instead it should be only used as superclass for specialized types of prices.
 */
public class PriceDescriber {

    private final String description;
    private final Price price;

    PriceDescriber(final String description, final Price price) {
        this.description = description;
        this.price = price;
    }

    /**
     * Gets the description of the price describer.
     * 
     * @return thet description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the price of the price describer.
     * 
     * @return the price
     */
    public Price getPrice() {
        return price;
    }

}
