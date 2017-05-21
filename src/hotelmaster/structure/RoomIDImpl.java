package hotelmaster.structure;

/**
 * Implementation of the interface.
 */
public class RoomIDImpl implements RoomID {

    private final int floor;
    private final int numberOnFloor;
    private static final char ROOM_FLOOR_SEPARATOR = ':';

    RoomIDImpl(final int floor, final int numberOnFloor) {
        this.floor = floor;
        this.numberOnFloor = numberOnFloor;
    }

    @Override
    public int getFloor() {
        return floor;
    }

    @Override
    public int getNumberOnFloor() {
        return numberOnFloor;
    }

    @Override
    public String getFullID() {
        final StringBuilder fullID = new StringBuilder();
        int roomZeros = (int) Math.log10((double) numberOnFloor
                / Hotel.instance().getFloorView().values().stream().max(Integer::compare).get().doubleValue());
        int floorZeros = (int) Math.log10((double) floor / (double) Hotel.instance().getFloorView().size());
        final String trailingZero = "0";
        while (floorZeros > 0) {
            floorZeros--;
            fullID.append(trailingZero);
        }
        fullID.append(floor);
        fullID.append(ROOM_FLOOR_SEPARATOR);
        while (roomZeros > 0) {
            roomZeros--;
            fullID.append(trailingZero);
        }
        fullID.append(numberOnFloor);
        return fullID.toString();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + floor;
        result = prime * result + numberOnFloor;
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
        if (!(obj instanceof RoomIDImpl)) {
            return false;
        }
        final RoomIDImpl other = (RoomIDImpl) obj;
        if (floor != other.floor) {
            return false;
        }
        return numberOnFloor == other.numberOnFloor;
    }

    @Override
    public int compareTo(final RoomID other) {
        return this.toString().compareTo(other.toString());
    }

}
