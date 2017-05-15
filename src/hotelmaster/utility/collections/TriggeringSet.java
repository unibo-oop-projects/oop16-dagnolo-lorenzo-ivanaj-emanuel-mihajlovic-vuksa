package hotelmaster.utility.collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

/**
 * A TriggeringCollection implemented through a HashSet.
 * 
 * @param <E>
 */
public class TriggeringSet<E> extends HashSet<E> implements TriggeringCollection<E, HashSet<E>> {

    /**
     * 
     */
    private static final long serialVersionUID = -6044850998959616287L;

    private final transient Multimap<CollectionOperation, Consumer<E>> actions;

    /**
     * Creates a new TriggeringHashSet.
     */
    public TriggeringSet() {
        super();
        this.actions = HashMultimap.create();
    }

    @Override
    public void addConsumer(final CollectionOperation operation, final Consumer<E> action) {
        this.actions.put(operation, action);
    }

    @Override
    public boolean add(final E element) {
        if (super.add(element)) {
            execute(CollectionOperation.ADD, element);
            return true;
        }
        return false;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean remove(final Object element) {
        if (super.remove(element)) {
            execute(CollectionOperation.REMOVE, (E) element);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeIf(final Predicate<? super E> filter) {
        final Set<E> toRemove = new HashSet<>();
        for (final E element : this) {
            if (filter.test(element)) {
                toRemove.add(element);
            }
        }
        final Iterator<E> iterator = toRemove.iterator();
        final boolean hasRemoved = !toRemove.isEmpty();
        while (iterator.hasNext()) {
            this.remove(iterator.next());
        }
        return hasRemoved;
    }

    private void execute(final CollectionOperation operation, final E element) {
        this.actions.get(operation).forEach(consumer -> consumer.accept(element));
    }
}
