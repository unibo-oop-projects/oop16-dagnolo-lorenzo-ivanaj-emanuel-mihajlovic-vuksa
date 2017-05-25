package hotelmaster.utility.collections;

import java.util.Collection;
import java.util.Set;

/**
 * A collection of elements which are sub-classes of the type T. For every
 * sub-class type, there may be no copies of elements.
 * 
 * @param <T>
 *            the upper bound type for the collection
 */
public interface TypeSetMap<T> {
    /**
     * Adds an element to the collection.
     * 
     * @param <E>
     *            the type of the element
     * 
     * @param element
     *            the element to be added
     * @return whether the element has been added or not
     */
    <E extends T> boolean add(E element);

    /**
     * Adds all the elements in the given collection.
     * 
     * @param <E>
     *            the type of the elements
     * @param elements
     *            the elements to be added
     * @return the elements o
     */
    <E extends T> boolean addAll(Collection<E> elements);

    /**
     * Adds an element to the collection.
     * 
     * @param <E>
     *            the type of the element
     * 
     * @param element
     *            the element to be removed
     * @return whether the element has been removed or not
     */
    <E extends T> boolean remove(E element);

    /**
     * Returns whether the collection contains a certain element.
     * 
     * @param <E>
     *            the type of the element
     * 
     * @param element
     *            the element to be checked
     * @return whether the element is in the collection or not
     */
    <E extends T> boolean contains(E element);

    /**
     * Returns all the elements of a certain type in the collection.
     * 
     * @param <E>
     *            the type of the elements
     * 
     * @param elementType
     *            the type of the elements to be retrieved
     * @return an ordered set of elements of the given type
     */
    <E extends T> Set<E> get(Class<E> elementType);

    /**
     * Returns all the elements of a certain type in the collection, from an
     * instance of the element.
     * 
     * @param <E>
     *            the type of the elements
     * @param element
     *            the element of the type to be returned.
     * @return an ordered set of elements of the given type
     */
    <E extends T> Set<E> getOfInstance(E element);

    /**
     * Instances a new TypeSetMap.
     * 
     * @param <T>
     *            the upper bound type
     * @return the new TypeSetMap
     */
    static <T> TypeSetMap<T> create() {
        return new TypeSetMapImpl<T>();
    }
}
