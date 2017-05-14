package hotelmaster.reservations;

import java.util.Map;

import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.structure.ModifiableRoom;

/**
 * An occupation with getters of its modifiable fields.
 */
public interface ModifiableOccupation extends Occupation {

    /**
     * Returns the stay of this occupation as a modifiable stay.
     * @return the modifiable stay
     */
    ModifiableStay getModifiableStay();

    /**
     * Returns the room of this occupation as a modifiable room.
     * @return the modifiable room
     */
    ModifiableRoom getModifiableRoom();

    /**
     * Returns the people of this occupation.
     * @return a Map linking a type of person to the amount of people of that
     *         type that are currently in the room.
     */
    Map<PersonPriceDescriber, Integer> getPeople();

}
