package secretary.entryday;

import secretary.documentamplate.DocumentTemplate;

/**
 * 
 * emanu.
 *
 */
public class ModificaDataIngresso extends DocumentTemplate {
    /**
     * 
     * @param testo
     */
    public ModificaDataIngresso(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(String documento) {
        new DataIngresso(documento);

    }
}
