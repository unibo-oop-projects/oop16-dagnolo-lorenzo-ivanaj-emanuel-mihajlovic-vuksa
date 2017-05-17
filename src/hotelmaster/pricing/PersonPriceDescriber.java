package hotelmaster.pricing;

import hotelmaster.utility.numbers.Product;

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
    public PersonPriceDescriber(final String description, final Product price) {
        super(description, price);
    }
}
