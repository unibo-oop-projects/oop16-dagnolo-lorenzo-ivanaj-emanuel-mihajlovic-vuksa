package gui.secretary.entryday;

import gui.secretary.documentamplate.DocumentTemplate;

/**
 * 
 * emanu.
 *
 */
public class ModificaDataIngresso extends DocumentTemplate {
    /**
     * 
     * @param testo
     *            is the label text
     */
    public ModificaDataIngresso(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(final String documento) {
        new DataIngresso(documento);

    }
}
