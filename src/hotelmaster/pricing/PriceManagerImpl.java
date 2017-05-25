package hotelmaster.pricing;

import hotelmaster.utility.collections.Trigger;
import hotelmaster.utility.collections.TriggerManager;
import hotelmaster.utility.collections.TriggeringOperation;
import hotelmaster.utility.collections.TriggeringTypeSetMapImpl;
import hotelmaster.utility.collections.TypeSetMap;

/**
 * A {@link PriceManager} implementation which relies on a {@link TypeSetMap}.
 */
public class PriceManagerImpl extends TriggeringTypeSetMapImpl<PriceDescriber> implements PriceManager {

    private final TriggerManager<PriceDescriber> ownTriggers;

    PriceManagerImpl() {
        super();
        ownTriggers = TriggerManager.create();
    }

    @Override
    public void addTrigger(final Trigger<PriceDescriber> trigger) {
        switch (trigger.getOperation()) {
        case ADD:
        case REMOVE:
            super.addTrigger(trigger);
            break;
        case UPDATE_ELEMENT:
            this.ownTriggers.add(trigger);
            break;
        default:
            throw new IllegalArgumentException("Invalid CollectionOperation operation");
        }
    }

    @Override
    public void setPriceValue(final PriceDescriber price, final double value) throws IllegalArgumentException {
        if (!super.contains(price)) {
            throw new IllegalArgumentException("The given PriceDescriber is not in this PriceManager");
        }
        price.setPrice(value);
        this.ownTriggers.execute(TriggeringOperation.UPDATE_ELEMENT, price);
    }
}
