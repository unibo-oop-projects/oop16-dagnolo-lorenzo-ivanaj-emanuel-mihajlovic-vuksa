package hotelmaster.pricing;

import hotelmaster.reservations.Stay;

/**
 * A PriceFormula calculates the price of the stay by following a certain
 * formula and applying it to the room's parameters.
 */
public interface PriceFormula {

    /**
     * Returns the cost of a stay.
     * 
     * @param stay
     *            the stay
     * @return the total cost of the stay
     */
    double calculate(final Stay stay);

}
