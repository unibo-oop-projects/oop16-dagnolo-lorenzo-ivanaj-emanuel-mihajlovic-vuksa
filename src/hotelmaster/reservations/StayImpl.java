package hotelmaster.reservations;

import java.util.Collections;
import java.util.Set;

import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.utility.time.FixedPeriod;

/**
 * The implementation of ModifiableStay.
 */
public class StayImpl implements ModifiableStay {

    private FixedPeriod dates;
    private final Client client;
    private boolean active;
    private StayTypePriceDescriber type;
    private final Set<StayExtraPriceDescriber> extras;
    private final Set<Occupation> occupations;

    StayImpl(final Client client, final FixedPeriod dates, final StayTypePriceDescriber type,
            final Set<StayExtraPriceDescriber> extras, final Set<Occupation> occupations) {
        this.client = client;
        this.dates = dates;
        this.type = type;
        this.extras = extras;
        this.occupations = occupations;
        active = false;
    }

    @Override
    public boolean isActive() {
        return this.active;
    }

    @Override
    public Client getClient() {
        return this.client;
    }

    @Override
    public FixedPeriod getDates() {
        return this.dates;
    }

    @Override
    public StayTypePriceDescriber getType() {
        return this.type;
    }

    @Override
    public Set<StayExtraPriceDescriber> getExtras() {
        return Collections.unmodifiableSet(this.extras);
    }

    @Override
    public Set<Occupation> getOccupations() {
        return Collections.unmodifiableSet(this.occupations);
    }

    @Override
    public double getTotalPrice() {
        // TODO return the actual price
        return 0;
    }

    @Override
    public <T extends StayManager> T getStayManager() {
        // TODO return an instanced staymanager
        return null;
    }

    @Override
    public int compareTo(final Stay o) {
        return this.dates.compareTo(o.getDates());
    }

    @Override
    public void setDates(final FixedPeriod dates) {
        this.dates = dates;
    }

    @Override
    public void setType(final StayTypePriceDescriber type) {
        this.type = type;
    }

    @Override
    public boolean addExtra(final StayExtraPriceDescriber extra) {
        return this.extras.add(extra);
    }

    @Override
    public boolean removeExtra(final StayExtraPriceDescriber extra) {
        return this.extras.remove(extra);
    }

    @Override
    public boolean addOccupation(final Occupation occupation) {
        return this.occupations.add(occupation);
    }

    @Override
    public void activate() {
        this.active = true;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((client == null) ? 0 : client.hashCode());
        result = prime * result + ((dates == null) ? 0 : dates.hashCode());
        result = prime * result + ((extras == null) ? 0 : extras.hashCode());
        result = prime * result + ((occupations == null) ? 0 : occupations.hashCode());
        result = prime * result + ((type == null) ? 0 : type.hashCode());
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
        if (!(obj instanceof StayImpl)) {
            return false;
        }
        final StayImpl other = (StayImpl) obj;
        if (client == null) {
            if (other.client != null) {
                return false;
            }
        } else if (!client.equals(other.client)) {
            return false;
        }
        if (dates == null) {
            if (other.dates != null) {
                return false;
            }
        } else if (!dates.equals(other.dates)) {
            return false;
        }
        if (extras == null) {
            if (other.extras != null) {
                return false;
            }
        } else if (!extras.equals(other.extras)) {
            return false;
        }
        if (occupations == null) {
            if (other.occupations != null) {
                return false;
            }
        } else if (!occupations.equals(other.occupations)) {
            return false;
        }
        if (type == null) {
            if (other.type != null) {
                return false;
            }
        } else if (!type.equals(other.type)) {
            return false;
        }
        return true;
    }

}
