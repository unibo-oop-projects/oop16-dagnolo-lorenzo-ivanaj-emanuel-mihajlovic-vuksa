package gui.secretary.pay;

import gui.secretary.documentamplate.DocumentTemplate;

/**
 * 
 * here the secretary convalidate the document before payment.
 *
 */
public class PayDoc extends DocumentTemplate {
    /**
     * 
     * @param testo
     *            is the text of label
     */
    public PayDoc(final String testo) {
        super(testo);
    }

    @Override
    public void nextOperations(final String document) {
        new Pagamento(document);
    }
}
