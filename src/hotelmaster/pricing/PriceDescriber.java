package hotelmaster.pricing;

import hotelmaster.structure.HotelEntity;
import hotelmaster.utility.numbers.StoredOperation;

/**
 * The base class describing a price. This class should never be instanced,
 * instead it should be only used as superclass for specialized types of prices.
 */
public class PriceDescriber implements Comparable<PriceDescriber>, HotelEntity {

    private final String description;
    private final StoredOperation price;

    PriceDescriber(final String description, final StoredOperation price) {
        this.description = description;
        this.price = price;
    }

    /**
     * Gets the description of the price describer.
     * 
     * @return thet description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Gets the price of the price describer.
     * 
     * @return the price
     */
    public StoredOperation getPrice() {
        return price;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((description == null) ? 0 : description.hashCode());
        result = prime * result + ((price == null) ? 0 : price.hashCode());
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
        if (!(obj instanceof PriceDescriber)) {
            return false;
        }
        final PriceDescriber other = (PriceDescriber) obj;
        if (description == null) {
            if (other.description != null) {
                return false;
            }
        } else if (!description.equals(other.description)) {
            return false;
        }
        if (price == null) {
            if (other.price != null) {
                return false;
            }
        } else if (!price.equals(other.price)) {
            return false;
        }
        return true;
    }

    @Override
    public int compareTo(final PriceDescriber o) {
        return description.compareTo(o.description);
    }
}
