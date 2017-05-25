package hotelmaster.utility.collections;

import java.util.function.Consumer;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

/**
 * Basic implementation of {@link TriggeringTypeSetMap} which relies on
 * {@link TypeSetMapImpl}.
 * 
 * @param <T>
 *            the supertype of the elements
 */
public class TriggeringTypeSetMapImpl<T> extends TypeSetMapImpl<T> implements TriggeringTypeSetMap<T> {

    private final Multimap<CollectionOperation, Consumer<T>> actions;

    TriggeringTypeSetMapImpl() {
        super();
        actions = HashMultimap.create();
    }

    @Override
    public <E extends T> boolean add(final E element) {
        if (super.add(element)) {
            this.execute(CollectionOperation.ADD, element);
            return true;
        }
        return false;
    }

    @Override
    public <E extends T> boolean remove(final E element) {
        if (super.remove(element)) {
            this.execute(CollectionOperation.REMOVE, element);
            return true;
        }
        return false;
    }

    @Override
    public void addConsumer(final CollectionOperation operation, final Consumer<T> action) {
        this.actions.put(operation, action);
    }

    private void execute(final CollectionOperation operation, final T element) {
        this.actions.get(operation).forEach(consumer -> consumer.accept(element));
    }
}
