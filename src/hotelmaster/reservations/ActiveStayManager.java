package hotelmaster.reservations;

/**
 * A stay manager which allows modifying an active stay's state and parameters.
 */
public interface ActiveStayManager extends StayManager {

    /**
     * Concludes the stay, removing it from the hotel and returning its total
     * cost. If the end date is not today's date, it is set to today's date and
     * the price is calculated as such.
     * 
     * @throws IllegalStateException
     *             the stay is not active
     * 
     * @return the cost of the removed stay
     */
    double checkout() throws IllegalStateException;
}
