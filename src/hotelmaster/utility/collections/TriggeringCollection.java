package hotelmaster.utility.collections;

import java.util.Collection;

/**
 * A collection which executes the given {@link Runnable}s on the given
 * {@link CollectionOperation}.
 * 
 * @param <T>
 *            the type of the collection
 * @param <E>
 *            the type of the elements
 */
public interface TriggeringCollection<E, T extends Collection<E>> {

    /**
     * Adds the given action to the triggers, linking it to the operation.
     * 
     * @param action
     *            the action to perform
     * @param operation
     *            the trigger for the action
     */
    void addTrigger(Runnable action, CollectionOperation operation);
}
