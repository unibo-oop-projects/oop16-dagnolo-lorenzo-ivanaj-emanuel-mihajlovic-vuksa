package hotelmaster.utility.numbers;

/**
 * An additive price.
 */
public class Additive implements Price {

    private final double value;

    Additive(final double value) {
        this.value = value;
    }

    @Override
    public double applyTo(final double value) {
        return value + this.value;
    }

    @Override
    public String toString() {
        return Double.toString(value);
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
