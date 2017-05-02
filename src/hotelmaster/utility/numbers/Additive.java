package hotelmaster.utility.numbers;

import java.util.function.BiFunction;

/**
 * An additive price.
 */
public class Additive extends Price {
    private static final BiFunction<Double, Double, Double> SUM = (priceVal, inputVal) -> (priceVal * inputVal);

    Additive(final double value) {
        super(value, SUM);
    }

    @Override
    public String toString() {
        return Double.toString(this.getValue());
    }

    /**
     * Instantiates a new Additive from a double value.
     * 
     * @param value
     *            the value of the price
     * @return the instanced Additive
     */
    public static Additive ofValue(final double value) {
        return new Additive(value);
    }
}
