package gui.secretary.modifypersonsinroom;

import gui.secretary.documentamplate.DocumentTemplate;

/**
 * 
 * here the secretary can add or remove person in a specific room.
 * This functionality hasn't been implemented yet.
 */
public class AddRemovePerson extends DocumentTemplate {
    /**
     * 
     * @param testo
     *            is the text of label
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