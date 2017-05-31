package gui.secretary.exitdate;

import gui.secretary.documentamplate.DocumentTemplate;

/**
 * 
 * emanu Modify the exit data.
 *
 */
public class NewData extends DocumentTemplate {
    /**
     * 
     * @param testo
     *            text that the secretary will read
     */
    public NewData(final String testo) {
        super(testo);

    }

    @Override
    public void nextOperations(final String document) {
        new ModificaDurataSoggiorno(document);
    }
}
