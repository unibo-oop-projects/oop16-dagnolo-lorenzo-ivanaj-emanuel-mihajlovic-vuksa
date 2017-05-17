package hotelmaster.utility.numbers;

import java.util.function.BiFunction;

/**
 * A product.
 */
public class Product extends StoredOperation {
    private static final BiFunction<Double, Double, Double> OPERATION = (priceVal, inputVal) -> (priceVal * inputVal);

    Product(final double value) {
        super(value, OPERATION);
    }

    @Override
    public String toString() {
        return this.getValue() * 100.0 + "%";
    }

    /**
     * Instantiates a new {@link Product} from a double value.
     * 
     * @param value
     *            the value.
     * @return the instanced {@link Product}
     */
    public static Product ofValue(final double value) {
        return new Product(value);
    }
}
