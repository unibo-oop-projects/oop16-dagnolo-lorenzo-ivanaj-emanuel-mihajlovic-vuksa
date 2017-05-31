package gui.secretary.staysupplement;

import gui.secretary.documentamplate.DocumentTemplate;

/**
 * 
 * the secretary will add supplement.
 *
 */
public class AddStaySupplement extends DocumentTemplate {
    /**
     * 
     * @param testo
     *            is the texxt of label
     */
    public AddStaySupplement(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(final String document) {
        new ConfirmAddSupplement(document);
    }
}