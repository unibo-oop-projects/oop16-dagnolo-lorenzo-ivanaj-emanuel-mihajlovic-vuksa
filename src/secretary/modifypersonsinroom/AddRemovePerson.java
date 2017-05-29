package secretary.modifypersonsinroom;

import secretary.documentamplate.DocumentTemplate;

/**
 * 
 * emanu.
 *
 */
public class AddRemovePerson extends DocumentTemplate {
    /**
     * 
     * @param testo
     */
    public AddRemovePerson(final String testo) {
        super(testo);
        // TODO Auto-generated constructor stub
    }

    @Override
    public void nextOperations(final String document) {
        new ConfirmAddRemovePerson(document);
    }
}