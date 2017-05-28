package hotelmaster.pricing;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;

import hotelmaster.database.admin.BasicPriceDescriberOperation;
import hotelmaster.utility.collections.Trigger;
import hotelmaster.utility.collections.TriggerManager;
import hotelmaster.utility.collections.TriggeringOperation;
import hotelmaster.utility.collections.TriggeringTypeSetMap;
import hotelmaster.utility.collections.TypeSetMap;

/**
 * A {@link PriceCollection} implementation which relies on a
 * {@link TypeSetMap}.
 */
public class PriceCollectionImpl implements PriceCollection {

    private final TriggeringTypeSetMap<PriceDescriber> prices;
    private final TriggerManager<PriceDescriber> ownTriggers;
    private final Map<Class<? extends PriceDescriber>, BasicPriceDescriberOperation> priceDataTransfer;

    PriceCollectionImpl() {
        super();
        this.ownTriggers = TriggerManager.create();
        this.prices = TriggeringTypeSetMap.create();
        this.priceDataTransfer = new HashMap<>();
        // TODO: load the map, if necessary
        this.setTriggers();
    }

    private void setTriggers() {
        this.prices.addTrigger(Trigger.create(TriggeringOperation.ADD, (price) -> {
            // TODO: write to data
        }));
        this.prices.addTrigger(Trigger.create(TriggeringOperation.REMOVE, (price) -> {
            // TODO: delete from data
        }));
        this.ownTriggers.add(Trigger.create(TriggeringOperation.UPDATE_ELEMENT, (price) -> {
            // TODO: update data
        }));
    }

    @Override
    public boolean setElement(final PriceDescriber oldVal, final PriceDescriber newVal) {
        if (!prices.contains(oldVal)) {
            return false;
        }
        oldVal.setPrice(newVal.getPrice());
        this.ownTriggers.execute(TriggeringOperation.UPDATE_ELEMENT, oldVal);
        return true;
    }

    @Override
    public boolean add(final PriceDescriber element) {
        return this.prices.add(element);
    }

    @Override
    public boolean addAll(final Collection<? extends PriceDescriber> elements) {
        return this.prices.addAll(elements);
    }

    @Override
    public boolean remove(final Object element) {
        return this.prices.remove(element);
    }

    @Override
    public boolean removeAll(final Collection<?> elements) {
        boolean modified = false;
        for (final Object element : elements) {
            if (this.prices.remove(element)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean removeIf(final Predicate<? super PriceDescriber> predicate) {
        return this.prices.removeIf(predicate);
    }

    @Override
    public boolean retainAll(final Collection<?> c) {
        return this.prices.retainAll(c);
    }

    @Override
    public void clear() {
        this.prices.clear();
    }

    @Override
    public boolean contains(final Object o) {
        return this.prices.contains(o);
    }

    @Override
    public boolean containsAll(final Collection<?> c) {
        return this.prices.containsAll(c);
    }

    @Override
    public boolean isEmpty() {
        return this.prices.isEmpty();
    }

    @Override
    public Iterator<PriceDescriber> iterator() {
        return this.prices.iterator();
    }

    @Override
    public int size() {
        return this.prices.size();
    }

    @Override
    public Object[] toArray() {
        return this.prices.toArray();
    }

    @Override
    public <T> T[] toArray(final T[] a) {
        return this.prices.toArray(a);
    }

    @Override
    public <E extends PriceDescriber> Set<E> get(final Class<E> elementType) {
        return this.prices.get(elementType);
    }

    @Override
    public <E extends PriceDescriber> Set<E> getOfInstance(final E element) {
        return this.prices.getOfInstance(element);
    }

    @Override
    public Collection<PriceDescriber> getAll() {
        return this.prices.getAll();
    }

}
