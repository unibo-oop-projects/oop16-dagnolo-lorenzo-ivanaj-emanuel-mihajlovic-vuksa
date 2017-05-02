package hotelmaster.pricing;

import hotelmaster.utility.numbers.Percentage;

/**
 * The price for a type of person.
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
        // TODO Auto-generated constructor stub
    }

}
