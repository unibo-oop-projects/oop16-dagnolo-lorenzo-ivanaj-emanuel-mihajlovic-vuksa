package hotelmaster.structure;

import java.util.Set;
import java.util.TreeSet;

import com.google.common.collect.ImmutableSet;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.reservations.Occupation;

/**
 * An implementation of the Room interface that extends OccupationBased in order
 * to reuse the code for Occupation management, which is shared by Stay and Room
 * implementations.
 */
public class RoomImpl implements ModifiableRoom {

    private final RoomID id;
    private RoomTypePriceDescriber type;
    private final Set<RoomExtraPriceDescriber> extras;
    private final Set<Occupation> occupations;

    RoomImpl(final RoomID id, final RoomTypePriceDescriber type, final Set<RoomExtraPriceDescriber> extras) {
        this.id = id;
        this.type = type;
        this.extras = extras;
        occupations = new TreeSet<>();
    }

    @Override
    public RoomID getID() {
        return id;
    }

    @Override
    public RoomTypePriceDescriber getType() {
        return type;
    }

    @Override
    public Set<RoomExtraPriceDescriber> getExtras() {
        return ImmutableSet.copyOf(extras);
    }

    @Override
    public Set<Occupation> getTimeTable() {
        return ImmutableSet.copyOf(occupations);
    }

    @Override
    public boolean addOccupation(final Occupation occ) {
        return occupations.add(occ);
    }

    @Override
    public boolean removeOccupation(final Occupation occ) {
        return occupations.remove(occ);
    }

    @Override
    public void setType(final RoomTypePriceDescriber type) {
        this.type = type;
    }

    @Override
    public boolean addExtra(final RoomExtraPriceDescriber extra) {
        return extras.add(extra);
    }

    @Override
    public boolean removeExtra(final RoomExtraPriceDescriber extra) {
        return extras.remove(extra);
    }

    @Override
    public int compareTo(final Room o) {
        return this.id.compareTo(o.getID());
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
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
        if (!(obj instanceof RoomImpl)) {
            return false;
        }
        final RoomImpl other = (RoomImpl) obj;
        if (id == null) {
            if (other.id != null) {
                return false;
            }
        } else if (!id.equals(other.id)) {
            return false;
        }
        return true;
    }

}
