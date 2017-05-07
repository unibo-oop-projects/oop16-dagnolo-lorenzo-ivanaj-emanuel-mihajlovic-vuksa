package hotelmaster.reservations;

import java.time.LocalDate;
import java.util.Map;

import hotelmaster.structure.DocumentType;

/**
 * The ID of a client responsible for a stay.
 */
public interface Client {

    /**
     * Returns the nominative given by the client.
     * 
     * @return the nominative
     */
    String getNominative();

    /**
     * Returns the birth date given by the client.
     * 
     * @return the birth date
     */
    LocalDate getBirthDate();

    /**
     * Returns every document associated with the client, along with its
     * DocumentType.
     * 
     * @return the documents
     */
    Map<DocumentType, String> getDocuments();

    /**
     * Creates a new client instance from the given parameters.
     * 
     * @param nominative
     *            the nominative
     * @param document
     *            the document string
     * @param documentType
     *            the document type
     * @param birthDate
     *            the date of birth
     * @return the instanced Client
     * @throws IllegalArgumentException
     *             the document string's length must be the same as the
     *             documentType.getFieldLength() value
     */
    static Client createNewClient(final String nominative, final String document, final DocumentType documentType,
            final LocalDate birthDate) throws IllegalArgumentException {
        // TODO: return an implementation of Client
        return null;
    }
}
