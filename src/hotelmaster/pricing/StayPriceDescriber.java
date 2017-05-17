package hotelmaster.pricing;

import hotelmaster.utility.numbers.StoredOperation;

/**
 * A price describer for stays.
 */
public abstract class StayPriceDescriber extends PriceDescriber {

    StayPriceDescriber(final String description, final StoredOperation price) {
        super(description, price);
    }

}
