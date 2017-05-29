package secretary.modifyboardtype;

import secretary.documentamplate.DocumentTemplate;

/**
 * 
 * emanu.
 *
 */
public class ModificaTipoPensione extends DocumentTemplate {
    /**
     * 
     * @param testo
     */
    public ModificaTipoPensione(final String testo) {
        super(testo);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void nextOperations(final String document) {
        new ModifyBoardType(document);

    }

}
