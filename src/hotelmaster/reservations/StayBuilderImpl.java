package hotelmaster.reservations;

import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import hotelmaster.exceptions.MissingEntityException;
import hotelmaster.exceptions.OccupiedRoomException;
import hotelmaster.pricing.PersonPriceDescriber;
import hotelmaster.pricing.StayExtraPriceDescriber;
import hotelmaster.pricing.StayTypePriceDescriber;
import hotelmaster.structure.Hotel;
import hotelmaster.structure.Room;
import hotelmaster.utility.time.FixedPeriod;

/**
 * The implementation of StayBuilder.
 */
public class StayBuilderImpl implements StayBuilder {

    private ModifiableStay stay;
    private StayTypePriceDescriber type;
    private final Set<StayExtraPriceDescriber> extras;
    private final Set<Occupation> occupations;
    private Client client;
    private FixedPeriod dates;
    private boolean firstStep;
    private boolean finalized;

    StayBuilderImpl() {
        this.extras = new TreeSet<>();
        this.occupations = new TreeSet<>();
        this.firstStep = true;
        this.finalized = false;
    }

    @Override
    public StayBuilder addRoom(final Room room, final Map<PersonPriceDescriber, Integer> people)
            throws MissingEntityException, IllegalStateException, OccupiedRoomException {
        secondStepCheck();
        for (final Occupation otherOccupation : room.getTimeTable()) {
            if (this.dates.overlaps(otherOccupation.getStay().getDates())) {
                throw new OccupiedRoomException("The room is occupied during this stay's dates");
            }
        }
        for (final PersonPriceDescriber personPrice : people.keySet()) {
            if (!Hotel.instance().hasPriceDescriber(personPrice)) {
                throw new MissingEntityException("A given PersonPriceDescriber does not exist in the hotel");
            }
        }
        this.occupations.add(new OccupationImpl(stay, room, people));
        return this;
    }

    @Override
    public StayBuilder setClient(final Client client) throws MissingEntityException, IllegalStateException {
        firstStepCheck();
        if (!Hotel.instance().getClientView().contains(client)) {
            throw new MissingEntityException("The given client does not exist in the hotel");
        }
        this.client = client;
        return this;
    }

    @Override
    public StayBuilder setDates(final FixedPeriod dates) throws IllegalStateException {
        firstStepCheck();
        this.dates = dates;
        return this;
    }

    @Override
    public StayBuilder setType(final StayTypePriceDescriber stayType)
            throws MissingEntityException, IllegalStateException {
        firstStepCheck();
        if (!Hotel.instance().hasPriceDescriber(stayType)) {
            throw new MissingEntityException("The given stay type does not exist in the hotel");
        }
        this.type = stayType;
        return this;
    }

    @Override
    public StayBuilder addExtra(final StayExtraPriceDescriber stayExtra)
            throws MissingEntityException, IllegalStateException {
        firstStepCheck();
        if (!Hotel.instance().hasPriceDescriber(stayExtra)) {
            throw new MissingEntityException("The given stay extra does not exist in the hotel");
        }
        this.extras.add(stayExtra);
        return this;
    }

    @Override
    public void complete() throws IllegalStateException {
        finalized = true;
    }

    /**
     * Throws an {@link IllegalStateException} if the builder isn't in the first
     * step.
     * 
     * @throws IllegalStateException
     */
    private void firstStepCheck() throws IllegalStateException {
        finalizedCheck();
        if (!this.firstStep) {
            throw new IllegalStateException("The builder is not in the first step anymore");
        }
    }

    /**
     * Throws an {@link IllegalStateException} if .
     * 
     * @throws IllegalStateException
     *             the builder isn't in the second step
     */
    private void secondStepCheck() throws IllegalStateException {
        finalizedCheck();
        firstStep = occupations.isEmpty() || client == null || dates == null || type == null;
        if (this.firstStep) {
            throw new IllegalStateException("The builder is not in the second step yet");
        } else {
            if (this.stay == null) {
                this.stay = new StayImpl(this.client, this.dates, this.type, this.extras, this.occupations);
            }

        }
    }

    private void finalizedCheck() throws IllegalStateException {
        if (this.finalized) {
            throw new IllegalStateException("The builder is finalized and may not be used anymore");
        }
    }
}
