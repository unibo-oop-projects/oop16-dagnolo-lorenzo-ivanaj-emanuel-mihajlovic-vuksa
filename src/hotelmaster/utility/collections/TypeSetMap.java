package hotelmaster.utility.collections;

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
     * Instances a new TypeSetMap.
     * 
     * @param <T>
     *            the upper bound type
     * @return the new TypeSetMap
     */
    static <T> TypeSetMap<T> create() {
        return new TypeSetMapImpl<T>();
    }

    /**
     * Supporting function for casting from an instance. This function is needed
     * when calling {@link TypeSetMap#get(Class)} since element#getClass()
     * returns a Class<?> instancet.
     * 
     * @param <T>
     *            the type of the element
     * @param element
     *            the element instance
     * @return the type
     */
    @SuppressWarnings("unchecked")
    static <T> Class<T> typeCast(final T element) {
        return (Class<T>) element.getClass();
    }
}
