package hotelmaster.pricing;

import hotelmaster.utility.numbers.Sum;

/**
 * The price for a room's extra.
 */
public class RoomExtraPriceDescriber extends RoomPriceDescriber {

    /**
     * Create a new RoomExtraPriceDescriber for a certain room extra.
     * 
     * @param description
     *            a short description
     * @param price
     *            the price
     */
    public RoomExtraPriceDescriber(final String description, final Sum price) {
        super(description, price);
    }
}
