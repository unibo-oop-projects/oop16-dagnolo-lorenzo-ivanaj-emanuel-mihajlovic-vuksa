package hotelmaster.reservations;

import java.time.LocalDate;

/**
 * The implementation of the Client interface.
 */
public class ClientImpl implements Client {

    private final String nominative;
    private final LocalDate birthDate;
    private final DocumentType docType;
    private final String document;

    ClientImpl(final String nominative, final LocalDate birthDate, final DocumentType docType, final String document) {
        this.nominative = nominative;
        this.birthDate = birthDate;
        this.docType = docType;
        this.document = document;
    }

    @Override
    public int compareTo(final Client o) {
        return this.nominative.compareTo(o.getNominative());
    }

    @Override
    public String getNominative() {
        return this.nominative;
    }

    @Override
    public LocalDate getBirthDate() {
        return this.birthDate;
    }

    @Override
    public DocumentType getDocumentType() {
        return this.docType;
    }

    @Override
    public String getDocument() {
        return this.document;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((docType == null) ? 0 : docType.hashCode());
        result = prime * result + ((document == null) ? 0 : document.hashCode());
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof ClientImpl)) {
            return false;
        }
        final ClientImpl other = (ClientImpl) obj;
        if (docType == null) {
            if (other.docType != null) {
                return false;
            }
        } else if (!docType.equals(other.docType)) {
            return false;
        }
        if (document == null) {
            if (other.document != null) {
                return false;
            }
        } else if (!document.equals(other.document)) {
            return false;
        }
        return true;
    }

}
