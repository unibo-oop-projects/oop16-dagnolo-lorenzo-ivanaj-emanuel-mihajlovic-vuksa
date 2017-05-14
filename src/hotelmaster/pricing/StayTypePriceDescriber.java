package hotelmaster.pricing;

/**
 * The price for a room's type.
 */
public class StayTypePriceDescriber extends PriceDescriber {

    /**
     * Create a new RoomTypePriceDescriber.
     * 
     * @param description
     *            a short description
     * @param price
     *            the price
     */
    public StayTypePriceDescriber(final String description, final Percentage price) {
        super(description, price);
        // TODO Auto-generated constructor stub
    }

    @Override
    public boolean isSingleType() {
        return true;
    }

}
