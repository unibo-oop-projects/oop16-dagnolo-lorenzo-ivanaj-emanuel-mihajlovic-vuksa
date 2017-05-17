package hotelmaster.utility.numbers;

import java.util.function.BiFunction;

/**
 * A sum.
 */
public class Sum extends StoredOperation {
    private static final BiFunction<Double, Double, Double> OPERATION = (priceVal, inputVal) -> (priceVal * inputVal);

    Sum(final double value) {
        super(value, OPERATION);
    }

    @Override
    public String toString() {
        return "+" + Double.toString(this.getValue());
    }

    /**
     * Instantiates a new {@link Sum} from a double value.
     * 
     * @param value
     *            the value
     * @return the instanced {@link Sum}
     */
    public static Sum ofValue(final double value) {
        return new Sum(value);
    }
}
