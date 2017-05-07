package hotelmaster.structure;

import java.util.Set;
import java.util.TreeSet;

import com.google.common.collect.ImmutableSet;

import hotelmaster.exceptions.OccupiedRoomException;
import hotelmaster.exceptions.PriceDescriberException;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.reservations.Occupation;

/**
 * An implementation of the Room interface that extends OccupationBased in order
 * to reuse the code for Occupation management, which is shared by Stay and Room
 * implementations.
 */
public class RoomImpl implements ModifiableRoom {

    private final Hotel hotel;
    private final RoomID id;
    private RoomTypePriceDescriber type;
    private final Set<RoomExtraPriceDescriber> extras;
    private final Set<Occupation> occupations;

    RoomImpl(final Hotel hotel, final RoomID id, final RoomTypePriceDescriber type,
            final Set<RoomExtraPriceDescriber> extras) {
        this.hotel = hotel;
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
    public void addOccupation(final Occupation occ) throws OccupiedRoomException {
        for (final Occupation other : occupations) {
            if (occ.getStay().getDates().overlaps(other.getStay().getDates())) {
                throw new OccupiedRoomException("Conflicting dates between different stays.");
            }
        }
        occupations.add(occ);
    }

    @Override
    public void removeOccupation(final Occupation occ) throws IllegalArgumentException {
        if (!occupations.remove(occ)) {
            throw new IllegalArgumentException("The occupation does not exist in this room");
        }
    }

    @Override
    public void setType(final RoomTypePriceDescriber type) throws PriceDescriberException {
        if (!hotel.getRoomTypes().contains(type)) {
            throw new PriceDescriberException("The hotel has no such room type");
        }
        this.type = type;
    }

    @Override
    public void addExtra(final RoomExtraPriceDescriber extra) throws PriceDescriberException, IllegalArgumentException {
        if (!hotel.getRoomExtras().contains(extra)) {
            throw new PriceDescriberException("The hotel has no such room extras");
        }
        if (!extras.add(extra)) {
            throw new IllegalArgumentException("This room already has that extra");
        }
    }

    @Override
    public void removeExtra(final RoomExtraPriceDescriber extra) throws IllegalArgumentException {
        if (!extras.remove(extra)) {
            throw new IllegalArgumentException("The room does not have the given extra");
        }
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
