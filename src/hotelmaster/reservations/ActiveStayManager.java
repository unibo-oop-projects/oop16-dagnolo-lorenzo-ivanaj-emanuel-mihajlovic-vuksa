package hotelmaster.reservations;

/**
 * A stay manager which allows modifying an active stay's state and parameters.
 */
public class ActiveStayManager extends StayManager {

    /**
     * Instantiates a new StayManager for active stays.
     * 
     * @param stay
     *            the stay to be managed
     */
    ActiveStayManager(final ModifiableStay stay) {
        super(stay, StayState.ACTIVE);
    }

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
    public double checkout() throws IllegalStateException {
        this.checkState();
        final double total = this.getStay().getTotalPrice();
        this.closeStay();
        return total;
    }
}
