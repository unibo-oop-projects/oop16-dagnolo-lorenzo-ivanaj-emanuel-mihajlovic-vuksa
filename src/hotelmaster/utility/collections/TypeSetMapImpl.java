package hotelmaster.utility.collections;

import java.util.Collection;
import java.util.Set;

import com.google.common.collect.Ordering;
import com.google.common.collect.SetMultimap;
import com.google.common.collect.TreeMultimap;

/**
 * A TypeMap implemented with guava's SetMultimap.
 * 
 * @param <T>
 *            the upper bound type
 */
public class TypeSetMapImpl<T> implements TypeSetMap<T> {

    private final SetMultimap<Class<? extends T>, ? extends T> elements;

    TypeSetMapImpl() {
        elements = TreeMultimap.create(Ordering.arbitrary(), Ordering.natural());
    }

    @Override
    public <E extends T> boolean add(final E element) {
        return this.innerGet(element.getClass()).add(element);
    }

    @Override
    public <E extends T> boolean addAll(final Collection<E> elements) {
        boolean modified = false;
        for (final E element : elements) {
            modified = this.add(element) && !modified ? true : false;
        }
        return modified;
    }

    @Override
    public <E extends T> boolean remove(final E element) {
        return this.innerGet(element.getClass()).remove(element);
    }

    @Override
    public <E extends T> boolean contains(final E element) {
        return this.innerGet(element.getClass()).contains(element);
    }

    @Override
    public <E extends T> Set<E> get(final Class<E> elementType) {
        return this.innerGet(elementType);
    }

    @Override
    public <E extends T> Set<E> getOfInstance(final E element) {
        return this.innerGet(element.getClass());
    }

    @SuppressWarnings("unchecked")
    private <E extends T, S extends Set<E>> S innerGet(final Object elementType) {
        return (S) elements.get((Class<E>) elementType);
    }

}
