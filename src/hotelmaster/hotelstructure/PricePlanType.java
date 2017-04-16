package hotelmaster.hotelstructure;

/**
 * Defines how many times a certain price will be counted, based on different
 * parameters.
 */
public enum PricePlanType {
    /**
     * The price is calculated once per stay.
     */
    perStay,
    /**
     * The price is calculated for every room the stay has.
     */
    perRoom,
    /**
     * The price is calculated for every person in the stay.
     */
    perPerson;
}
