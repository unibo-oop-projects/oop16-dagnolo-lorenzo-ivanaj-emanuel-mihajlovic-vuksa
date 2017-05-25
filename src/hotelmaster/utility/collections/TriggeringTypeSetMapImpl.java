package hotelmaster.utility.collections;

/**
 * Basic implementation of {@link TriggeringTypeSetMap} which relies on
 * {@link TypeSetMapImpl}.
 * 
 * @param <T>
 *            the supertype of the elements
 */
public class TriggeringTypeSetMapImpl<T> extends TypeSetMapImpl<T> implements TriggeringTypeSetMap<T> {

    private final TriggerManager<T> triggers;

    /**
     * Instances an empty TypeSetMap with no triggers.
     */
    protected TriggeringTypeSetMapImpl() {
        super();
        this.triggers = TriggerManager.create();
    }

    @Override
    public <E extends T> boolean add(final E element) {
        if (super.add(element)) {
            this.triggers.execute(TriggeringOperation.ADD, element);
            return true;
        }
        return false;
    }

    @Override
    public <E extends T> boolean remove(final E element) {
        if (super.remove(element)) {
            this.triggers.execute(TriggeringOperation.REMOVE, element);
            return true;
        }
        return false;
    }

    @Override
    public void addTrigger(final Trigger<T> trigger) {
        this.triggers.add(trigger);
    }

}
