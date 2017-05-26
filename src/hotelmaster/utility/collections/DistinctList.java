package hotelmaster.utility.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Collectors;

/**
 * An ArrayList which allows no duplicates or null elements to be added.
 * 
 * @param <E>
 */
public class DistinctList<E> extends ArrayList<E> {

    /**
     * 
     */
    private static final long serialVersionUID = -3619417918469960215L;

    @Override
    public boolean add(final E e) throws IllegalArgumentException {
        if (!this.isValid(e)) {
            return false;
        }
        return super.add(e);
    }

    @Override
    public void add(final int index, final E element) throws IllegalArgumentException {
        if (this.isValid(element)) {
            super.add(index, element);
        }
    }

    @Override
    public boolean addAll(final Collection<? extends E> c) {
        return this.addAll(this.size(), c);
    }

    @Override
    public boolean addAll(final int index, final Collection<? extends E> c) {
        /*
         * 1. Removes all elements that already exist in the list or are null
         * 2. Removes duplicates
         */
        return super.addAll(index, c.stream().filter(other -> other != null && !this.contains(other)).distinct()
                .collect(Collectors.toList()));
    }

    private boolean isValid(final E toAdd) throws IllegalArgumentException {
        if (toAdd == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }
        return !this.contains(toAdd);
    }
}
