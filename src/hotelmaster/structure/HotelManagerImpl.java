package hotelmaster.structure;

import java.util.concurrent.atomic.AtomicInteger;

import hotelmaster.exceptions.MissingEntityException;
import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.PriceDescriber;
import hotelmaster.pricing.RoomExtraPriceDescriber;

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
        return ModifiableHotel.instance().getPricesOf(typeCast(priceDescriber)).add(priceDescriber);
    }

    @Override
    public <T extends PriceDescriber> boolean removePriceDescriber(final T priceDescriber) {
        return ModifiableHotel.instance().getPricesOf(typeCast(priceDescriber)).remove(priceDescriber);
    }

    @Override
    public int addFloor() {
        return ModifiableHotel.instance().addFloor();
    }

    @Override
    public int removeFloor() throws RoomRemovalException {
        if (Hotel.instance().getRoomView().stream()
                .filter(room -> room.getID().getFloor() == Hotel.instance().getFloorView().size()
                        && !room.getTimeTable().isEmpty())
                .count() > 0) {
            throw new RoomRemovalException("Cannot remove floor: it has occupied rooms");
        }
        return ModifiableHotel.instance().removeFloor();
    }

    @Override
    public void addRooms(final int floor, final int amount, final RoomTemplate template)
            throws MissingEntityException, IllegalArgumentException {
        if (amount < 0 || floor < 0 || !template.getRoomType().isPresent()
                || Hotel.instance().getFloorView().size() < floor) {
            throw new IllegalArgumentException("Invalid argument for function HotelManager#addRooms");
        }
        if (!template.getRoomExtras().stream().allMatch(extra -> Hotel.instance().hasPriceDescriber(extra))) {
            throw new MissingEntityException("The room template has an extra that is not present in the Hotel");
        }
        if (!Hotel.instance().hasPriceDescriber(template.getRoomType().get())) {
            throw new MissingEntityException("The room template's type is not present in the Hotel");
        }
        int roomsToAdd = amount;
        final AtomicInteger roomsOnFloor = ModifiableHotel.instance().roomsOnFloors().get(floor);
        while (roomsToAdd > 0) {
            roomsToAdd--;
            final ModifiableRoom newRoom = ModifiableRoom.blank(floor, roomsOnFloor.incrementAndGet());
            for (final RoomExtraPriceDescriber extra : template.getRoomExtras()) {
                newRoom.addExtra(extra);
            }
            newRoom.setType(template.getRoomType().get());
            ModifiableHotel.instance().getRooms().add(newRoom);
        }
    }

    @Override
    public void removeRoom(final Room room) throws RoomRemovalException, IllegalArgumentException {
        if (!Hotel.instance().getRoomView().contains(room)) {
            throw new IllegalArgumentException("The room does not exist in the hotel");
        }
        if (!room.getTimeTable().isEmpty()) {
            throw new RoomRemovalException("The room has stays associated to it");
        }
    }

    @Override
    public RoomTemplate getBlankRoomTemplate() {
        // TODO Auto-generated method stub
        return null;
    }

    @SuppressWarnings("unchecked")
    private <T extends PriceDescriber> Class<T> typeCast(final T priceDescriber) {
        return (Class<T>) priceDescriber.getClass();
    }
}
