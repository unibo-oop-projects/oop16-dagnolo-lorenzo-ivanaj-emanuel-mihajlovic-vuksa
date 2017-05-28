package hotelmaster.utility.collections;

import java.util.Collection;
import java.util.Set;

/**
 * A set extending the {@link Triggering} interface.
 * 
 * @param <E>
 *            the type of the elements
 */
public interface TriggeringSet<E> extends Triggering<E>, Set<E> {

    /**
     * Instances a new {@link TriggeringSet}.
     * 
     * @param <E>
     *            the type of the elements
     * @return the new instance
     */
    static <E> TriggeringSet<E> create() {
        return new TriggeringSetImpl<>();
    }

    /**
     * Instances a new {@link TriggeringSet} with the given elements.
     * 
     * @param <E>
     *            the type of the elements
     * @param collection
     *            the elements
     * @return the new instance
     */
    static <E> TriggeringSet<E> fromCollection(Collection<? extends E> collection) {
        return new TriggeringSetImpl<>(collection);
    }
}
