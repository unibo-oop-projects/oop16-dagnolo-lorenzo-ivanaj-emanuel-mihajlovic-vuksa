package gui.secretary.modifyboardtype;

import gui.secretary.documentamplate.DocumentTemplate;

/**
 * 
 * Modify board type.
 *
 */
public class ModificaTipoPensione extends DocumentTemplate {
    /**
     * 
     * @param testo
     *            is the text of label
     */
    public ModificaTipoPensione(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(final String document) {
        new ModifyBoardType(document);

    }

}
