package hotelmaster.hotelstructure;

/**
 * A builder for PriceDescriber.
 */
public interface PriceDescriberBuilder {
    /**
     * Set the human-readable string description which explains the functions of
     * this PriceDescriber and when it should be used.
     * 
     * @param description
     *            the description string
     * @return function pattern - this function returns the object itself
     */
    PriceDescriberBuilder description(final String description);

    /**
     * Set the type of price which the instanced PriceDescriber will define.
     * 
     * @param priceType
     *            the type of price
     * @return function pattern - this function returns the object itself
     */
    PriceDescriberBuilder priceType(final PriceType priceType);

    /**
     * Add a price along with its additionType to the already-defined-beforehand
     * prices.
     * 
     * @param additionType
     *            the way in which this price will be factored in the sum total.
     *            check the PriceAdditionType enum for further information
     * @param price
     *            an object containing the numeric value of the price and the
     *            ways in which it will be factored in the sum total. check the
     *            Price interface for further information
     * @return function pattern - this function returns the object itself
     */
    PriceDescriberBuilder addPrice(final PriceAdditionType additionType, final Price price);

    /**
     * Finalizes the PriceDescriber into an instanced object.
     * @return the PriceDescriber instance
     */
    PriceDescriber build();
}
