package hotelmaster.utility.collections;

import java.util.Collection;
import java.util.function.Consumer;

/**
 * A collection which executes the given {@link Consumer}s on the given
 * {@link CollectionOperation}.
 * 
 * @param <T>
 *            the type of the collection
 * @param <E>
 *            the type of the elements
 */
public interface TriggeringCollection<E, T extends Collection<E>> {

    /**
     * Adds the given action to the triggers, linking it to the operation. If
     * the operation involves an element of the collection, the consumer is
     * called on it.
     * 
     * @param action
     *            the action to perform
     * @param operation
     *            the trigger for the action
     */
    void addConsumer(CollectionOperation operation, Consumer<E> action);
}
