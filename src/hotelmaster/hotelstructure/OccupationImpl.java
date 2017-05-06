package hotelmaster.hotelstructure;

import java.util.Map;

import com.google.common.collect.ImmutableMap;

import hotelmaster.pricing.PersonPriceDescriber;

/**
 * An implementation of Occupation.
 */
public class OccupationImpl implements Occupation {

    private final Stay stay;
    private final Room room;
    private final Map<PersonPriceDescriber, Integer> people;

    OccupationImpl(final Stay stay, final Room room, final Map<PersonPriceDescriber, Integer> people) {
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
    public Map<PersonPriceDescriber, Integer> getPeople() {
        return ImmutableMap.copyOf(people);
    }

}
