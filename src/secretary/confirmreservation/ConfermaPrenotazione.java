package secretary.confirmreservation;

import secretary.VisualizzazioneCamerePrenotate;
import secretary.documentamplate.DocumentTemplate;

/**
 * 
 * emanu.
 *
 */
public class ConfermaPrenotazione extends DocumentTemplate {
    /**
     * 
     * @param testo
     */
    public ConfermaPrenotazione(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(String documento) {
        new VisualizzazioneCamerePrenotate();
    }
}
