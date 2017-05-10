package hotelmaster.structure;

/**
 * 
 */
public enum DocumentType {

    /**
     * Passport.
     */
    PASSPORT("passaporto", 9),
    /**
     * Driver's license.
     */
    DRIVERSLICENSE("patente", 10),
    /**
     * Health insurance.
     */
    HEALTHINSURANCE("tessera sanitaria", 16),
    /**
     * Paper ID card.
     */
    ID_TRAD("carta d'identità tradizionale", 7),
    /**
     * Electronic ID card.
     */
    ID_ELEC("carta d'identità elettronica", 9),
    /**
     * Residency permit.
     */
    RESIDENCYPERMIT("permesso di soggiorno", 10);

    private String description;
    private int fieldLength;

    /**
     * Private enum constructor.
     * 
     * @param description
     *            a string description of this document
     * @param fieldLength
     *            the required amount of characters for this document
     */
    DocumentType(final String description, final int fieldLength) {
        this.description = description;
        this.fieldLength = fieldLength;
    }

    /**
     * Returns the required amount of characters for this type of document.
     * 
     * @return the amount of characters
     */
    public int getFieldLength() {
        return this.fieldLength;
    }

    @Override
    public String toString() {
        return this.description;
    }
}
