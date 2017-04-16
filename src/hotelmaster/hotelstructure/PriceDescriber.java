package hotelmaster.hotelstructure;

import java.util.Set;

/**
 * An instance of PriceDescriber defines an existing type of price which can be
 * factored into the total price of a stay based on various parameters, defined
 * in the Price interface. All the numeric values which are to be added to the
 * total sum price of a stay are defined through one PriceDescriber.
 */
public interface PriceDescriber {
    /**
     * Get the description of this PriceDescriber.
     * 
     * @return the human-readable description for this PriceDescriber
     */
    String getDescription();

    /**
     * Get the type of price this PriceDescriber defines.
     * 
     * @return the type of price this PriceDescriber defines
     */
    PriceType getPriceType();

    /**
     * Get the prices linked to this PriceDescriber.
     * 
     * @return the prices linked to this PriceDescriber
     */
    Set<Price> getPrices();

    /**
     * Get a builder for PriceDescriber.
     * 
     * @return a builder for PriceDescriber
     */
    static PriceDescriberBuilder builder() {
        return new PriceDescriberBuilderImpl();
    }
}
