package hotelmaster.pricing;

/**
 * The price for a type of person. Not single-type.
 */
public class PersonPriceDescriber extends PriceDescriber {

    /**
     * Create a new PersonPriceDescriber for a certain type of person.
     * 
     * @param description
     *            a short description
     * @param price
     *            the price
     */
    public PersonPriceDescriber(final String description, final Percentage price) {
        super(description, price);
    }

    @Override
    public boolean isSingleType() {
        return false;
    }
}
