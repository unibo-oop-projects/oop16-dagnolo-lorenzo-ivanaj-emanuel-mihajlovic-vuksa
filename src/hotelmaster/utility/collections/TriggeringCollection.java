package hotelmaster.utility.collections;

import java.util.Collection;
import java.util.function.Consumer;

/**
 * An interface which executes all {@link Consumer}s on the given
 * {@link TriggeringOperation}.
 * 
 * @param <E>
 *            the type of the elements
 */
public interface TriggeringCollection<E> extends Collection<E> {

    /**
     * Adds the given action to the triggers, linking it to the operation.
     * Whenever an implementation performs a given {@link TriggeringOperation},
     * the relevant {@link Consumer}s should be called.
     * 
     * @param action
     *            the action to perform
     * @param operation
     *            the trigger for the action
     */
    void addConsumer(TriggeringOperation operation, Consumer<E> action);
}
