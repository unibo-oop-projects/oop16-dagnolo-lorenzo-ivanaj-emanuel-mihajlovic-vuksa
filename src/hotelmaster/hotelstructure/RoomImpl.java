package hotelmaster.hotelstructure;

import java.util.Set;
import java.util.TreeSet;

import com.google.common.collect.ImmutableSet;

import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * An implementation of the Room interface that extends OccupationBased in order
 * to reuse the code for Occupation management, which is shared by Stay and Room
 * implementations.
 */
public class RoomImpl extends OccupationBased implements Room {

    private final RoomID id;
    private final RoomTypePriceDescriber type;
    private final Set<RoomExtraPriceDescriber> extras;

    RoomImpl(final RoomID id, final RoomTypePriceDescriber type, final Set<RoomExtraPriceDescriber> extras) {
        super(new TreeSet<>());
        this.id = id;
        this.type = type;
        this.extras = extras;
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
        return this.getOccupations();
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

    @Override
    public int compareTo(final Room o) {
        return this.id.compareTo(o.getID());
    }
}
