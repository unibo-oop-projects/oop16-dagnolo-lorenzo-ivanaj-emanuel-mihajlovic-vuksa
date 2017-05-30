package hotelmaster.test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import hotelmaster.pricing.RoomTypePriceDescriber;
import hotelmaster.structure.Hotel;
import hotelmaster.structure.HotelManager;
import hotelmaster.structure.RoomTemplate;

/**
 * Tests for {@link HotelManager}.
 */
public class HotelManagerTest {

    /**
     * 
     */
    @org.junit.Test
    public void roomCreation() {
        final HotelManager hotelManager = HotelManager.create();
        final RoomTypePriceDescriber singleRoom = new RoomTypePriceDescriber("single", 30, 0.5, 1);
        assertTrue(hotelManager.addPriceDescriber(singleRoom));
        assertTrue(Hotel.instance().hasPriceDescriber(singleRoom));
        assertFalse(hotelManager.addPriceDescriber(singleRoom));
        final RoomTemplate template = RoomTemplate.create();
        //hotelManager.addRooms(0, 1, template);
    }
}
