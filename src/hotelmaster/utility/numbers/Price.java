package hotelmaster.utility.numbers;

/**
 * Defines a single numeric price.
 */
public interface Price {
    /**
     * Applies the price to a double value.
     * @param value the value to be applied to
     * @return the resulting value
     */
    double applyTo(double value);
}
