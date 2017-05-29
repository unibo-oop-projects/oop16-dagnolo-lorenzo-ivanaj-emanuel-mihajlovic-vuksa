package secretary.closereservation;

import secretary.confirmreservation.ViewReservation;
import secretary.documentamplate.DocumentTemplate;

/**
 * 
 * emanu Here, the secretary, will see the reservation of a specific document,
 * then, he/she can delete it.
 *
 */
public class ConfirmCloseReservation extends DocumentTemplate {
    /**
     * 
     * @param testo
     */
    public ConfirmCloseReservation(final String testo) {
        super(testo);
    }

    /**
     * 
     * @param args
     */
    public static void main(final String[] args) {
        // TODO Auto-generated method stub

    }

    @Override
    public void nextOperations(String documento) {
        new ViewReservation(documento);
        // TODO Auto-generated method stub

    }

}
