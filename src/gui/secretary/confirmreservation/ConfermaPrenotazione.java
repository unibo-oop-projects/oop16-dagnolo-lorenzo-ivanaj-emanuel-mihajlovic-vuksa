package gui.secretary.confirmreservation;

import gui.secretary.documentamplate.DocumentTemplate;

//CHECKSTYLE:OFF
/**
 * 
 * the secretary confirm a specific reservation.
 *
 */
public class ConfermaPrenotazione extends DocumentTemplate {
    /**
     * 
     * @param testo
     *            is the text of label
     */
    public ConfermaPrenotazione(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(final String documento) {
        new ViewReservation(documento);
    }
}
