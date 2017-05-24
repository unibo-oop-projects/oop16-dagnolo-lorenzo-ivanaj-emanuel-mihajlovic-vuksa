package hotelmaster.pricing;

import hotelmaster.structure.HotelEntity;

/**
 * The base class describing a price. This class should never be instanced,
 * instead it should be only used as superclass for specialized types of prices.
 */
public class PriceDescriber implements Comparable<PriceDescriber>, HotelEntity {

    private final String description;
    private final double price;

    PriceDescriber(final String description, final double price) {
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
    public double getPrice() {
        return price;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((description == null) ? 0 : description.hashCode());
        long temp;
        temp = Double.doubleToLongBits(price);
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
        return Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price);
    }

    @Override
    public int compareTo(final PriceDescriber o) {
        return description.compareTo(o.description);
    }

    @Override
    public String toString() {
        return this.description;
    }
}
