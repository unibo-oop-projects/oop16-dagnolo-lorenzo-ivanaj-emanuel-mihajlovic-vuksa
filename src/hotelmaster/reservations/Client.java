package hotelmaster.reservations;

import java.time.LocalDate;

import hotelmaster.structure.HotelEntity;

/**
 * The ID of a client responsible for a stay.
 */
public interface Client extends Comparable<Client>, HotelEntity {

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
     * Returns the type of the document that the client used to register the
     * stay.
     * 
     * @return this client's document's type
     */
    DocumentType getDocumentType();

    /**
     * Returns the document of this client.
     * 
     * @return this client's document
     */
    String getDocument();

    /**
     * Creates a new client instance from the given parameters.
     * 
     * @param nominative
     *            the nominative
     * @param birthDate
     *            the date of birth
     * @param document
     *            the document string
     * @param documentType
     *            the document type
     * @return the instanced Client
     * @throws IllegalArgumentException
     *             the document string's length must be the same as the
     *             documentType.getFieldLength() value
     */
    static Client create(final String nominative, final LocalDate birthDate, final DocumentType documentType,
            final String document) throws IllegalArgumentException {
        return new ClientImpl(nominative, birthDate, documentType, document);
    }
}
