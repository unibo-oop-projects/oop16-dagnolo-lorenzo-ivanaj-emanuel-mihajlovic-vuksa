package hotelmaster.hotelstructure;

import java.util.Optional;
import java.util.Set;
import hmutility.time.FixedPeriod;
import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;

// TODO: decide where to keep the period which defines the stay's duration

public interface Stay {

    StayTypePriceDescriber getType();

    Optional<Set<StayExtraPriceDescriber>> getExtras();

    Set<OccupiedRoom> getRooms();
}
