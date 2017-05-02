package hotelmaster.utility.numbers;

import java.util.function.BiFunction;

/**
 * Defines a single numeric price. This class should never be instanced: it
 * should be extended by an appropriately-named class that defines the
 * BiFunction applier in its constructor, such as Additive and Percentage.
 */
public class Price {

    private final double value;
    private final BiFunction<Double, Double, Double> applier;

    /**
     * In order to apply a price, a BiFunction is required. When applying the
     * BiFunction, the first parameter is the value of the price while the
     * second parameter is the value the price is being applied to.
     * 
     * @param value
     * @param applier
     */
    Price(final double value, final BiFunction<Double, Double, Double> applier) {
        this.value = value;
        this.applier = applier;
    }

    /**
     * Applies the price to a double value.
     * 
     * @param value
     *            the value to be applied to
     * @return the resulting value
     */
    public double applyTo(final double value) {
        return applier.apply(this.value, value);
    }

    /**
     * Gets the value of the price.
     * 
     * @return the value
     */
    public double getValue() {
        return value;
    }
}
