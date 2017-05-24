package hotelmaster.reservations;

/**
 * A type of document in a hotel.
 */
public class DocumentType {

    private final String description;
    private final int fieldLength;

    /**
     * Creates a new document type with the given description and field length.
     * 
     * @param description
     *            a string description of this document
     * @param fieldLength
     *            the required amount of characters for this document
     */
    public DocumentType(final String description, final int fieldLength) {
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

    /**
     * Returns the description of the document type.
     * 
     * @return the description string
     */
    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        return new StringBuilder().append(this.description).append(" (max. ").append(this.fieldLength).append(")")
                .toString();
    }
}
