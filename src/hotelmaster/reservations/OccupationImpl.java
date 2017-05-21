package hotelmaster.reservations;

import java.util.HashMap;
import java.util.Map;

import com.google.common.collect.ImmutableMap;

import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.structure.ModifiableRoom;
import hotelmaster.structure.Room;

/**
 * An implementation of Occupation.
 */
public class OccupationImpl implements ModifiableOccupation {

    private final ModifiableStay stay;
    private final ModifiableRoom room;
    private Map<PersonPriceDescriber, Integer> people;

    OccupationImpl(final ModifiableStay stay, final ModifiableRoom room,
            final Map<PersonPriceDescriber, Integer> people) {
        this.stay = stay;
        this.room = room;
        this.people = people;
    }

    @Override
    public Stay getStay() {
        return this.stay;
    }

    @Override
    public Room getRoom() {
        return this.room;
    }

    @Override
    public Map<PersonPriceDescriber, Integer> getPeopleView() {
        return ImmutableMap.copyOf(people);
    }

    @Override
    public int compareTo(final Occupation o) {
        return this.stay.getDates().compareTo(o.getStay().getDates());
    }

    @Override
    public ModifiableStay getModifiableStay() {
        return this.stay;
    }

    @Override
    public ModifiableRoom getModifiableRoom() {
        return this.room;
    }

    @Override
    public void setPeople(final Map<PersonPriceDescriber, Integer> people) {
        this.people = new HashMap<>(people);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((people == null) ? 0 : people.hashCode());
        result = prime * result + ((room == null) ? 0 : room.hashCode());
        result = prime * result + ((stay == null) ? 0 : stay.hashCode());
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
        if (!(obj instanceof OccupationImpl)) {
            return false;
        }
        final OccupationImpl other = (OccupationImpl) obj;
        if (people == null) {
            if (other.people != null) {
                return false;
            }
        } else if (!people.equals(other.people)) {
            return false;
        }
        if (room == null) {
            if (other.room != null) {
                return false;
            }
        } else if (!room.equals(other.room)) {
            return false;
        }
        if (stay == null) {
            if (other.stay != null) {
                return false;
            }
        } else if (!stay.equals(other.stay)) {
            return false;
        }
        return true;
    }

}
