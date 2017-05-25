package hotelmaster.structure;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import hotelmaster.exceptions.MissingEntityException;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.PriceDescriber;
import hotelmaster.pricing.RoomExtraPriceDescriber;
import hotelmaster.pricing.RoomTypePriceDescriber;

/**
 * The implementation of HotelManager.
 */
public class HotelManagerImpl implements HotelManager {

    HotelManagerImpl() {
        /*
         * No fields need to be set, since the HotelManager operates on the
         * static Hotel instance.
         */
    }

    @Override
    public <T extends PriceDescriber> boolean addPriceDescriber(final T priceDescriber) {
        // TODO: create price describer in data
        return ModifiableHotel.instance().getPriceManager().add(priceDescriber);
    }

    @Override
    public <T extends PriceDescriber> boolean setPriceDescriber(final T priceDescriber, final double value) {
        final Optional<T> foundPrice = ModifiableHotel.instance().getPriceManager().getOfInstance(priceDescriber)
                .stream().filter(price -> price.getClass().equals(priceDescriber.getClass())
                        && price.getDescription().equals(priceDescriber.getDescription()))
                .findAny();
        if (foundPrice.isPresent()) {
            ModifiableHotel.instance().getPriceManager().setPriceValue(priceDescriber, value);
        }
        return true;
    }

    @Override
    public <T extends PriceDescriber> boolean removePriceDescriber(final T priceDescriber) {
        // TODO: remove price describer from data
        return ModifiableHotel.instance().getPriceManager().getOfInstance(priceDescriber).remove(priceDescriber);
    }

    @Override
    public int addFloors(final int amount) {
        return ModifiableHotel.instance().addFloors(amount);
    }

    @Override
    public int removeFloor(final int floorToRemove) throws RoomRemovalException, IllegalArgumentException {
        if (floorToRemove < 0) {
            throw new IllegalArgumentException("The floor must be a positive integer or 0");
        }
        if (Hotel.instance().getRoomView().stream().filter(room -> room.getID().getFloor() == floorToRemove)
                .anyMatch(room -> !room.getOccupationsView().isEmpty())) {
            throw new RoomRemovalException("Cannot remove floor " + floorToRemove);
        }
        ModifiableHotel.instance().getRooms().removeIf(room -> room.getID().getFloor() == floorToRemove);
        return 0;
    }

    @Override
    public int removeFloors(final int amount) throws RoomRemovalException {
        int toRemove = amount;
        // gets the rooms on the last floor and checks if they have any stays
        while (toRemove > 0) {
            final int floorToRemove = Hotel.instance().getFloorView().size() - toRemove;
            if (Hotel.instance().getRoomView().stream()
                    .filter(room -> room.getID().getFloor() == floorToRemove && !room.getOccupationsView().isEmpty())
                    .count() > 0) {
                throw new RoomRemovalException("Cannot remove floor " + floorToRemove + ": it has occupied rooms");
            }
            toRemove--;
        }
        return ModifiableHotel.instance().removeFloors(amount);
    }

    @Override
    public void addRooms(final int floor, final int amount, final RoomTemplate template)
            throws MissingEntityException, IllegalArgumentException {
        if (amount < 0 || floor < 0 || !template.getRoomType().isPresent()
                || Hotel.instance().getFloorView().size() < floor) {
            throw new IllegalArgumentException("Invalid argument for function HotelManager#addRooms");
        }
        if (template.getRoomExtras().stream().anyMatch(extra -> !Hotel.instance().hasPriceDescriber(extra))) {
            throw new MissingEntityException(RoomExtraPriceDescriber.class);
        }
        if (!Hotel.instance().hasPriceDescriber(template.getRoomType().get())) {
            throw new MissingEntityException(RoomTypePriceDescriber.class);
        }
        int amountOfRooms = amount;
        final Iterator<Integer> gaps = ModifiableHotel.instance().getFloorGaps(floor);
        /*
         * While there are rooms to add:
         * 1.   Checks if there are gaps between the rooms for each room to add.
         * 
         * 2.   a.  No gaps: the new room's number is equal to the current amount of rooms.
         *      b.  Gaps: the new room's number is retrieved from the iterator of gaps.
         * 
         * 3.   Creates the room from the RoomTemplate.
         * 
         * 4.   Adds the room to the hotel.
         */
        final List<ModifiableRoom> roomsToAdd = new ArrayList<>(amount);
        while (amountOfRooms > 0) {
            amountOfRooms--;
            final int roomNumber = gaps.hasNext() ? gaps.next()
                    : (int) Hotel.instance().getRoomView().stream().filter(room -> room.getID().getFloor() == floor)
                            .count();
            final ModifiableRoom newRoom = ModifiableRoom.create(floor, roomNumber);
            for (final RoomExtraPriceDescriber extra : template.getRoomExtras()) {
                newRoom.getExtras().add(extra);
            }
            newRoom.setType(template.getRoomType().get());
            roomsToAdd.add(newRoom);
        }
        ModifiableHotel.instance().getRooms().addAll(roomsToAdd);
    }

    @Override
    public void removeRoom(final Room room) throws RoomRemovalException, IllegalArgumentException {
        if (!Hotel.instance().getRoomView().contains(room)) {
            throw new IllegalArgumentException("The room does not exist in the hotel");
        }
        if (!room.getOccupationsView().isEmpty()) {
            throw new RoomRemovalException("The room has stays associated to it");
        }
    }
}
