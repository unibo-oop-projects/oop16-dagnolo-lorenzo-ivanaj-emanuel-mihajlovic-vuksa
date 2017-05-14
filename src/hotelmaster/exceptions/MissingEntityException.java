package hotelmaster.exceptions;

/**
 * A certain type-entity, such as a PriceDescriber or a Document type, does not
 * exist in the hotel.
 */
public class MissingEntityException extends HotelMasterException {

    /**
     * 
     */
    private static final long serialVersionUID = 6673823214496423534L;

    /**
     * 
     */
    public MissingEntityException() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * 
     * @param arg0
     *            description
     * @param arg1
     *            cause
     */
    public MissingEntityException(final String arg0, final Throwable arg1) {
        super(arg0, arg1);
        // TODO Auto-generated constructor stub
    }

    /**
     * 
     * @param arg0
     *            description
     */
    public MissingEntityException(final String arg0) {
        super(arg0);
        // TODO Auto-generated constructor stub
    }

    /**
     * 
     * @param arg0
     *            cause
     */
    public MissingEntityException(final Throwable arg0) {
        super(arg0);
        // TODO Auto-generated constructor stub
    }

}
