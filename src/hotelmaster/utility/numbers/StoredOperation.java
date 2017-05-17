package hotelmaster.utility.numbers;

import java.util.function.BiFunction;

/**
 * Defines a double value associated with an operation. This class should never
 * be instanced: it should be extended by an appropriately-named class that
 * defines the BiFunction applier in its constructor: see {@link Sum} and
 * {@link Product}.
 */
public abstract class StoredOperation {

    private final double value;
    // a BiFunction is used in order to avoid instantiations of the function
    // each time it is called
    private final BiFunction<Double, Double, Double> applier;

    /**
     * In order to apply an operation, a BiFunction defining it is required. The
     * value of the StoredOperation is the first argument of the BiFunction, and
     * the given parameter is the second argument when calling
     * {@link BiFunction#apply}.
     * 
     * @param value
     *            the value parameter of the price
     * @param applier
     *            the function which applies the price
     */
    StoredOperation(final double value, final BiFunction<Double, Double, Double> applier) {
        this.value = value;
        this.applier = applier;
    }

    /**
     * Applies the StoredOperation to a double value.
     * 
     * @param parameter
     *            the parameter of this operation
     * @return the resulting value
     */
    public double applyTo(final double parameter) {
        return applier.apply(this.value, parameter);
    }

    /**
     * Gets the value of the operation.
     * 
     * @return the value
     */
    public double getValue() {
        return value;
    }

    /**
     * Returns a string representation of this operation.
     * 
     * @return the string
     */
    public abstract String toString();

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((applier == null) ? 0 : applier.hashCode());
        long temp;
        temp = Double.doubleToLongBits(value);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof StoredOperation)) {
            return false;
        }
        final StoredOperation other = (StoredOperation) obj;
        if (applier == null) {
            if (other.applier != null) {
                return false;
            }
        } else if (!applier.equals(other.applier)) {
            return false;
        }
        return Double.doubleToLongBits(value) == Double.doubleToLongBits(other.value);
    }
}
