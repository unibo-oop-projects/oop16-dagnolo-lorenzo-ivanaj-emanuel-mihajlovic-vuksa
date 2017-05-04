package hotelmaster.hotelstructure;

import java.util.List;
import java.util.Set;

import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;

/**
 * A stay defined in a certain period of time. Contains the rooms, stay extras
 * and stay type linked to it.
 */
public interface Stay {
    /**
     * Returns the type of the stay.
     * 
     * @return the type
     */
    StayTypePriceDescriber getType();

    /**
     * Returns the extras of the stay, if there are any.
     * 
     * @return the extras
     */
    Set<StayExtraPriceDescriber> getExtras();

    /**
     * Returns the rooms linked to the stay.
     * 
     * @return the rooms
     */
    List<Occupation> getRooms();
}
