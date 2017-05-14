package hotelmaster.pricing;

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
    public RoomExtraPriceDescriber(final String description, final Additive price) {
        super(description, price);
    }

    @Override
    public boolean isSingleType() {
        return false;
    }

}
