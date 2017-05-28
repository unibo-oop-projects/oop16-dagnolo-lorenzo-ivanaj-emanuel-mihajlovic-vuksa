package hotelmaster.pricing;

/**
 * A dummy price.
 */
public class DummyPrice extends PriceDescriber {

    /**
     * Accepts only the price, since it is a DummyPrice.
     * 
     * @param price
     *            the price
     */
    public DummyPrice(final double price) {
        super("dummy", price);
    }

}
