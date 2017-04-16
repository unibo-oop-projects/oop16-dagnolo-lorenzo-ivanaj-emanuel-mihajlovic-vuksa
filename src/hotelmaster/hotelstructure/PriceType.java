package hotelmaster.hotelstructure;

/**
 * Defines the various types of prices.
 */
public enum PriceType {
    /**
     * Defines a type of room, for example double bed or single bed.
     */
    roomType,
    /**
     * Defines a bonus relevant to the room, for example a sea view.
     */
    roomExtra,
    /**
     * Defines a type of stay, for example full board and half board.
     */
    stayType,
    /**
     * Defines a bonus relevant to the stay, for example a parking slot.
     */
    stayExtra,
    /**
     * Defines a tier of person, for example kids, teens and adults.
     */
    personPrice;
}
