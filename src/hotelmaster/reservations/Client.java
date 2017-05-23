package hotelmaster.reservations;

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
     * Returns the residency country of the client.
     * 
     * @return the country
     */
    String getCountry();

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
     * Returns the client's phone number.
     * 
     * @return this client's phone number
     */
    String getPhoneNumber();

    /**
     * Creates a new client instance from the given parameters.
     * 
     * @param nominative
     *            the nominative
     * @param country
     *            the residency country of the client
     * @param document
     *            the document string
     * @param documentType
     *            the document type
     * @param phoneNumber
     *            the phone number of the client
     * 
     * @return the instanced Client
     * @throws IllegalArgumentException
     *             the document string's length must be the same as the
     *             documentType.getFieldLength() value
     */
    @SuppressWarnings("PMD.UseObjectForClearerAPI") // this is the containing
                                                    // object.
    static Client create(final String nominative, final String country, final DocumentType documentType,
            final String document, final String phoneNumber) throws IllegalArgumentException {
        return new ClientImpl(nominative, country, documentType, document, phoneNumber);
    }
}
