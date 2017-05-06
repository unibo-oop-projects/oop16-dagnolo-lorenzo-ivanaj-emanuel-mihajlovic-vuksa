package hotelmaster.exceptions;

/**
 * The PriceDescriber already exists in the hotel.
 */
public class PriceDescriberException extends HotelMasterException {

    /**
     * 
     */
    private static final long serialVersionUID = 6673823214496423534L;

    /**
     * 
     */
    public PriceDescriberException() {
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
    public PriceDescriberException(final String arg0, final Throwable arg1) {
        super(arg0, arg1);
        // TODO Auto-generated constructor stub
    }

    /**
     * 
     * @param arg0
     *            description
     */
    public PriceDescriberException(final String arg0) {
        super(arg0);
        // TODO Auto-generated constructor stub
    }

    /**
     * 
     * @param arg0
     *            cause
     */
    public PriceDescriberException(final Throwable arg0) {
        super(arg0);
        // TODO Auto-generated constructor stub
    }

}
