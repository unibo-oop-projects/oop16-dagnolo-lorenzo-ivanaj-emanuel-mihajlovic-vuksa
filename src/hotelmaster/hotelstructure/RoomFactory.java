package hotelmaster.hotelstructure;

/**
 * A factory for creating rooms based on the amount of rooms per floor and floors. 
 */
public interface RoomFactory {

    /**
     * Whether the factory still has to produce rooms or not.
     * @return the boolean
     */
    boolean hasNext();

    /**
     * Get the next room, if more rooms are to be created.
     * @return the room
     * @throws IllegalStateException the factory has created all of its rooms
     */
    Room getRoom() throws IllegalStateException;
}
