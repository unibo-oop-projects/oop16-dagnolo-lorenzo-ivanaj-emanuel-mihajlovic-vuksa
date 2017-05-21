package hotelmaster.utility.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Predicate;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;

/**
 * A {@link NoDupsList} which triggers certain actions whenever elements are
 * added or removed.
 * 
 * @param <E>
 *            the type of the list's elements
 */
public class TriggeringNoDupsList<E> extends NoDupsList<E> implements TriggeringList<E> {

    /**
     * 
     */
    private static final long serialVersionUID = 6808821050347330256L;

    private final Multimap<TriggeringOperation, Consumer<E>> actions;

    /**
     * Creates a new TriggeringArrayList.
     */
    public TriggeringNoDupsList() {
        super();
        this.actions = HashMultimap.create();
    }

    @Override
    public void addConsumer(final TriggeringOperation operation, final Consumer<E> action) {
        this.actions.put(operation, action);
    }

    @Override
    public boolean add(final E element) {
        if (super.add(element)) {
            execute(TriggeringOperation.ADD, element);
            return true;
        }
        return false;
    }

    @Override
    public void add(final int index, final E element) {
        execute(TriggeringOperation.ADD, element);
        super.add(index, element);
    }

    @Override
    public boolean addAll(final Collection<? extends E> c) {
        final int sizeBefore = this.size();
        c.forEach(other -> this.add(other));
        return sizeBefore != this.size();
    }

    @Override
    public boolean addAll(final int index, final Collection<? extends E> c) {
        final int sizeBefore = this.size();
        final Iterator<? extends E> iter = c.iterator();
        int i = 0;
        while (iter.hasNext()) {
            this.add(index + i, iter.next());
            i++;
        }
        return sizeBefore != this.size();
    }

    @Override
    public E remove(final int index) {
        final int sizeBefore = this.size();
        final E element = super.remove(index);
        if (element != null && this.size() != sizeBefore) {
            execute(TriggeringOperation.REMOVE, (E) element);
        }
        return element;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean remove(final Object element) {
        if (super.remove(element)) {
            execute(TriggeringOperation.REMOVE, (E) element);
            return true;
        }
        return false;
    }

    @Override
    public boolean removeIf(final Predicate<? super E> filter) {
        final Iterator<E> iter = this.iterator();
        boolean removed = false;
        while (iter.hasNext()) {
            if (filter.test(iter.next())) {
                iter.remove();
                removed = true;
            }
        }
        return removed;
    }

    @Override
    public boolean removeAll(final Collection<?> c) {
        final int prevSize = this.size();
        c.forEach(other -> this.removeIf(elem -> elem.equals(other)));
        return prevSize != this.size();
    }

    private void execute(final TriggeringOperation operation, final E element) {
        this.actions.get(operation).forEach(consumer -> consumer.accept(element));
    }

}
