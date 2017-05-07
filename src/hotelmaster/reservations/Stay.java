package hotelmaster.reservations;

import java.util.Set;

import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.utility.time.FixedPeriod;

/**
 * A stay defined in a certain period of time. Contains the rooms, stay extras
 * and stay type linked to it.
 */
public interface Stay extends Comparable<Stay> {

    /**
     * Get the nominative associated to this stay.
     * 
     * @return the nominative
     */
    Client getClient();

    /**
     * Returns the period of time linked to this stay.
     * 
     * @return the FixedPeriod dates
     */
    FixedPeriod getDates();

    /**
     * Returns the type of the stay.
     * 
     * @return the type
     */
    StayTypePriceDescriber getType();

    /**
     * Returns the extras of the stay, if there are any.
     * 
     * @return the extras
     */
    Set<StayExtraPriceDescriber> getExtras();

    /**
     * Returns the rooms linked to the stay.
     * 
     * @return the rooms
     */
    Set<Occupation> getOccupations();

    /**
     * Returns the total price of the stay.
     * 
     * @return the price of the stay
     */
    double getTotalPrice();
}
