package hotelmaster.pricing;

import hotelmaster.utility.numbers.Additive;

/**
 * The price for a room's extra.
 */
public class RoomExtraPriceDescriber extends PriceDescriber {

    /**
     * Create a new RoomExtraPriceDescriber for a certain room extra.
     * 
     * @param description
     *            a short description
     * @param price
     *            the price
     */
    public RoomExtraPriceDescriber(final String description, final Additive price) {
        super(description, price);
        // TODO Auto-generated constructor stub
    }

}
