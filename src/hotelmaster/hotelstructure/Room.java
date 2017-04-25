package hotelmaster.hotelstructure;

import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import java.util.Optional;
import java.util.Set;

/**
 * A room in a hotel.
 */
public interface Room {

    /**
     * Get the unique identifier of the room, made up by floor number and room number in its floor.
     * @return the integer
     */
    int getID();

    /**
     * Get the floor on which the room is.
     * @return the integer
     */
    int getFloor();

    /**
     * Get the type of the room.
     * @return the type
     */
    RoomTypePriceDescriber getType();

    /**
     * Get the extras in the room, if existing.
     * @return an optional containing the possible set of room extras
     */
    Optional<Set<RoomExtraPriceDescriber>> getExtras();

    /**
     * Instantiate a new factory for creating rooms.
     * @param floors the amount of floors for the new rooms
     * @param roomsPerFloor the amount of rooms for each floor
     * @return the RoomFactory
     */
    static RoomFactory getFactory(final int floors, final int roomsPerFloor) {
        return new RoomFactoryImpl(floors, roomsPerFloor);
    }
}
