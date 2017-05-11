package hotelmaster.database.secretary;

import java.time.LocalDate;

import hotelmaster.exceptions.GuestException;

/**
 * Manages the operations with guests (secretary level).
 */
public interface GuestDB {
    /**
     * Register a new guest for a booking.
     * @param docum the document
     * @param name the nominative
     * @param birth the birth date
     * @param residence the residence
     * @param docType the type of document
     * @throws GuestException if this guest already exists
     */
    void insertGuest(String docum, String name, LocalDate birth, String residence, String docType) throws GuestException;
    /**
     * Update an existing guest's document.
     * @param oldDocument the old document
     * @param newDocument the new document
     * @param typeofDocument the new type of document
     * @throws GuestException if this document already exists
     */
    void updateDocument(String oldDocument, String newDocument, String typeofDocument) throws GuestException;
    /**
     * Remove a guest.
     * @param document the number of document, that identifies the guest
     * @throws GuestException if this guest cannot be removed (active booking or stay)
     */
    void removeGuest(String document) throws GuestException;

}