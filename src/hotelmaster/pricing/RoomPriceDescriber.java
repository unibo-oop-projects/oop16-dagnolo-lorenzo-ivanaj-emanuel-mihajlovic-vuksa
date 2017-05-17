package hotelmaster.pricing;

import hotelmaster.utility.numbers.StoredOperation;

/**
 * A price describer for rooms.
 */
public abstract class RoomPriceDescriber extends PriceDescriber {

    RoomPriceDescriber(final String description, final StoredOperation price) {
        super(description, price);
        // TODO Auto-generated constructor stub
    }

}
