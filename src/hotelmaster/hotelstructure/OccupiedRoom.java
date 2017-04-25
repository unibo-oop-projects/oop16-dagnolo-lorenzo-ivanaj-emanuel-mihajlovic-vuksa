package hotelmaster.hotelstructure;

import java.util.Map;
import hotelmaster.pricing.PersonPriceDescriber;

public interface OccupiedRoom extends Room {

    Map<PersonPriceDescriber, Integer> getPeople();
}
