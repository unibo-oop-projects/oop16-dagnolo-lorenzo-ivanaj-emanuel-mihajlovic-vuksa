package hotelmaster.test;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.junit.Test;

import hotelmaster.exceptions.MissingEntityException;
import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.reservations.Client;
import hotelmaster.reservations.Stay;
import hotelmaster.reservations.StayBuilder;
import hotelmaster.reservations.StayBuilderFirstStep;
import hotelmaster.reservations.StayBuilderSecondStep;
import hotelmaster.reservations.StayManager;
import hotelmaster.structure.Hotel;
import hotelmaster.structure.HotelManager;
import hotelmaster.structure.Room;
import hotelmaster.utility.time.FixedPeriod;

/**
 * Tests related to {@link Stay}s, {@link StayBuilder}s and
 * {@link StayManager}s.
 */
@SuppressWarnings("PMD.EmptyCatchBlock")
public class StayTest extends DataSourceTest {

    /**
     * If there are no rooms, creates the rooms.
     */
    @Test
    public void createStay() {
        final PersonPriceDescriber person;
        final StayTypePriceDescriber type;
        final StayExtraPriceDescriber addedExtra;
        final StayExtraPriceDescriber notAddedExtra;
        if (Hotel.instance().getPriceView(PersonPriceDescriber.class).isEmpty()) {
            person = new PersonPriceDescriber("adult", 1);
            assertTrue("Should be able to add a price describer", HotelManager.create().addPriceDescriber(person));
        } else {
            person = Hotel.instance().getPriceView(PersonPriceDescriber.class).iterator().next();
        }
        if (Hotel.instance().getPriceView(StayTypePriceDescriber.class).isEmpty()) {
            type = new StayTypePriceDescriber("fullboard", 1);
            assertTrue("Should be able to add a price describer", HotelManager.create().addPriceDescriber(type));
        } else {
            type = Hotel.instance().getPriceView(StayTypePriceDescriber.class).iterator().next();
        }
        if (Hotel.instance().getPriceView(StayExtraPriceDescriber.class).isEmpty()) {
            addedExtra = new StayExtraPriceDescriber("pool", 1, false);
            assertTrue("Should be able to add a price describer", HotelManager.create().addPriceDescriber(addedExtra));
        } else {
            addedExtra = Hotel.instance().getPriceView(StayExtraPriceDescriber.class).iterator().next();
        }
        notAddedExtra = new StayExtraPriceDescriber("somerandompricename", 3, true);
        HotelManager.create().addPriceDescriber(notAddedExtra);
        final StayBuilderFirstStep firstStep = StayBuilder.create();
        final Map<PersonPriceDescriber, Integer> people = new HashMap<>();
        final Room room = TestHelper.createAndGetRoom();
        people.put(person, 1);
        firstStep.setClient(Client.create("dummy", "dummy", Hotel.instance().getDocuments().iterator().next(),
                "1234567890", "phoneNumber"));
        try {
            firstStep.setDates(FixedPeriod.of(LocalDate.now().minusDays(2), LocalDate.now().plusDays(2)));
            fail("Shouldn't be able to create a stay beginning earlier than today");
        } catch (IllegalArgumentException e) {
            // all good
        }
        try {
            firstStep.setDates(FixedPeriod.of(LocalDate.now(), LocalDate.now().plusDays(2)));
            firstStep.setDates(FixedPeriod.of(LocalDate.now().plusDays(2), LocalDate.now().plusDays(4)));
        } catch (IllegalArgumentException e) {
            fail("A stay can begin today or later");
        }
        try {
            firstStep.addExtra(new StayExtraPriceDescriber("somerandomgibberishname", 1, false));
            fail("The stay extra is not in the hotel, an exception should occour");
        } catch (MissingEntityException e) {
            // all good
        } catch (IllegalStateException e) {
            fail("The stay extra should be missing");
        }
        try {
            firstStep.addExtra(addedExtra);
        } catch (MissingEntityException e) {
            fail("The stay extra is in the hotel");
        } catch (IllegalStateException e) {
            fail("The stay extra should be missing");
        }
        try {
            firstStep.setType(new StayTypePriceDescriber("somerandomgibberishname", 1));
            fail("The stay type is not in the hotel, an exception should occour");
        } catch (MissingEntityException e) {
            // all good
        } catch (IllegalStateException e) {
            fail("The stay type should be missing");
        }
        try {
            firstStep.setType(type);
        } catch (MissingEntityException e) {
            fail("The stay type is in the hotel");
        } catch (IllegalStateException e) {
            fail("The stay type should be missing");
        }
        final StayBuilderSecondStep secondStep;
        try {
            secondStep = firstStep.getSecondStep();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        } catch (IllegalStateException e) {
            e.printStackTrace();
            try {
                firstStep.addExtra(notAddedExtra);
                fail("The builder should be out of phase 1");
            } catch (MissingEntityException e1) {
                fail("The stay extra is in the hotel");
            } catch (IllegalStateException e1) {
                // all good
            }
        }
    }
}
