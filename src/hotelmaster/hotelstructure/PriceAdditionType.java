package hotelmaster.hotelstructure;

/**
 * The way in which a price will be factored in the sum total. In order to
 * describe the addition: X will be the base price upon which the described
 * price is added, Y will be the value of the price which will be added and Z
 * will be the final price.
 */
public enum PriceAdditionType {
    /**
     * The price is additive. Z = X + Y
     */
    additive,
    /**
     * The price is multiplicative. Z = X * Y
     */
    multiplicative;
}
