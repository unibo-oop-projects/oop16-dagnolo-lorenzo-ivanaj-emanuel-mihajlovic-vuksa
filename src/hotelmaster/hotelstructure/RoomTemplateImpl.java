package hotelmaster.hotelstructure;

import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;

import com.google.common.collect.ImmutableSet;

import hotelmaster.exceptions.PriceDescriberException;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * A basic implementation of the RoomTemplate interface.
 */
public class RoomTemplateImpl implements RoomTemplate {

    private final Hotel hotel;
    private RoomTypePriceDescriber type;
    private final Set<RoomExtraPriceDescriber> extras;

    RoomTemplateImpl(final Hotel hotel) {
        this.hotel = hotel;
        this.type = null;
        this.extras = new TreeSet<>();
    }

    @Override
    public RoomTemplate setRoomType(final RoomTypePriceDescriber roomType) throws PriceDescriberException {
        if (!hotel.getRoomTypes().contains(roomType)) {
            throw new PriceDescriberException("Hotel does not contain the given RoomType");
        }
        this.type = roomType;
        return this;
    }

    @Override
    public RoomTemplate addRoomExtra(final RoomExtraPriceDescriber roomExtra)
            throws PriceDescriberException, IllegalArgumentException {
        if (!hotel.getRoomExtras().contains(roomExtra)) {
            throw new PriceDescriberException("Hotel does not contain the given RoomType");
        }
        if (!this.extras.add(roomExtra)) {
            throw new IllegalArgumentException("The RoomExtra has already been added");
        }
        return this;
    }

    /**
     * Returns the RoomType, if it has been set.
     * 
     * @return an Optional containing the RoomType
     */
    protected Optional<RoomTypePriceDescriber> getRoomType() {
        if (type == null) {
            return Optional.empty();
        } else {
            return Optional.of(type);
        }
    }

    /**
     * Returns all the RoomExtra that have been added.
     * 
     * @return a set of RoomExtra
     */
    protected Set<RoomExtraPriceDescriber> getRoomExtras() {
        return ImmutableSet.copyOf(extras);
    }
}
