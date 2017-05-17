package hotelmaster.utility.numbers;

import java.util.Set;

/**
 * The summation a set of {@link StoredOperation}s applied to a parameter.
 */
public class Summation extends CustomFunction {

    private final Set<StoredOperation> operations;

    /**
     * Instances a new Summation with the given parameters.
     * 
     * @param operations
     *            the operations to iterate over
     */
    public Summation(final Set<StoredOperation> operations) {
        this.operations = operations;
    }

    @Override
    public double calculate(final double parameter) {
        double total = 0;
        for (final StoredOperation operation : operations) {
            total += operation.applyTo(parameter);
        }
        return total;
    }

}
