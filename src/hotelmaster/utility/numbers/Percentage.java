package hotelmaster.utility.numbers;

import java.util.function.BiFunction;

/**
 * A percentage price.
 */
public class Percentage extends Price {
    private static final BiFunction<Double, Double, Double> PRODUCT = (priceVal, inputVal) -> (priceVal * inputVal);

    Percentage(final double value) {
        super(value, PRODUCT);
    }

    @Override
    public String toString() {
        return this.getValue() * 100.0 + "%";
    }

    /**
     * Instantiates a new Percentage from a double value.
     * 
     * @param value
     *            the value of the price.
     * @return the instanced Percentage
     */
    public static Percentage ofValue(final double value) {
        return new Percentage(value);
    }
}
