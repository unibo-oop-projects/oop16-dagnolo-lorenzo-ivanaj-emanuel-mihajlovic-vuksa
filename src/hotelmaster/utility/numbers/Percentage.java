package hotelmaster.utility.numbers;

/**
 * A percentage price.
 */
public class Percentage implements Price {

    private final double value;

    Percentage(final double value) throws IllegalArgumentException {
        if (value < 0.0 || value > 1.0) {
            throw new IllegalArgumentException("Value must be between 0 and 1.");
        }
        this.value = value;
    }

    @Override
    public double applyTo(final double value) {
        return value * this.value;
    }

    @Override
    public String toString() {
        return this.value * 100.0 + "%";
    }

    /**
     * Instantiates a new Percentage from a double value.
     * @param value the value of the price. Must be between 0 and 1
     * @return the instanced Percentage
     * @throws IllegalArgumentException the price must be between 0 and 1 
     */
    public static Percentage ofValue(final double value) throws IllegalArgumentException {
        return new Percentage(value);
    }

}
