package hotelmaster.utility.numbers;

import net.objecthunter.exp4j.function.Function;

/**
 * Utility static methods related to the exp4j library.
 */
public final class Exp4jUtilities {

    private Exp4jUtilities() {
        // nothing to do here
    }

    /**
     * Returns the {@link Function} equivalent of this stored operation.
     * 
     * @param operation
     *            the operation of which a function should be parsed.
     * @param functionName
     *            the name of the function which will be returned
     * @return the {@link Function} equivalent
     */
    public static Function parseFunction(final StoredOperation operation, final String functionName) {
        return new Function(functionName, 1) {

            @Override
            public double apply(final double... arg0) {
                return operation.applyTo(arg0[0]);
            }

        };
    }
}
