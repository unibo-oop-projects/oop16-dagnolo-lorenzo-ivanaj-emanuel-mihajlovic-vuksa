package hotelmaster.utility.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/**
 * A {@link DistinctList} which triggers certain actions whenever elements are
 * added or removed.
 * 
 * @param <E>
 *            the type of the list's elements
 */
public class TriggeringDistinctList<E> extends DistinctList<E> implements Triggering<E> {

    /**
     * 
     */
    private static final long serialVersionUID = 6808821050347330256L;

    private final transient TriggerManager<E> actions;

    /**
     * Creates a new TriggeringArrayList.
     */
    public TriggeringDistinctList() {
        super();
        this.actions = TriggerManager.create();
    }

    @Override
    public void addTrigger(final Trigger<E> trigger) {
        switch (trigger.getOperation()) {
        case ADD:
        case REMOVE:
            this.actions.add(trigger);
            break;
        default:
            throw new IllegalArgumentException("Unsupported TriggeringOperation");
        }

    }

    @Override
    public boolean add(final E element) {
        if (super.add(element)) {
            this.actions.execute(TriggeringOperation.ADD, element);
            return true;
        }
        return false;
    }

    @Override
    public void add(final int index, final E element) {
        this.actions.execute(TriggeringOperation.ADD, element);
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
            this.actions.execute(TriggeringOperation.REMOVE, element);
        }
        return element;
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean remove(final Object element) {
        if (super.remove(element)) {
            this.actions.execute(TriggeringOperation.REMOVE, (E) element);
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

}
