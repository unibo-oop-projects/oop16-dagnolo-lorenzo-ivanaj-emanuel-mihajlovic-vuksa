package hotelmaster.utility.collections;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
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

    private final transient Multimap<CollectionOperation, Runnable> actions;

    /**
     * Creates a new TriggeringHashSet.
     */
    public TriggeringSet() {
        super();
        this.actions = HashMultimap.create();
    }

    @Override
    public void addTrigger(final Runnable action, final CollectionOperation operation) {
        this.actions.put(operation, action);
    }

    @Override
    public boolean add(final E element) {
        if (super.add(element)) {
            execute(CollectionOperation.ADD);
            return true;
        }
        return false;
    }

    @Override
    public boolean remove(final Object element) {
        if (super.remove(element)) {
            execute(CollectionOperation.REMOVE);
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
        final boolean retVal = !toRemove.isEmpty();
        while (iterator.hasNext()) {
            this.remove(iterator.next());
        }
        return retVal;
    }

    private void execute(final CollectionOperation operation) {
        this.actions.get(operation).forEach(runnable -> runnable.run());
    }
}
