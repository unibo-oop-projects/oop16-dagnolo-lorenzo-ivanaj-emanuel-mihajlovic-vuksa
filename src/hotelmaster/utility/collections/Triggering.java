package hotelmaster.utility.collections;

import java.util.function.Consumer;

/**
 * An interface which executes all {@link Consumer}s on the given
 * {@link TriggeringOperation}.
 * 
 * @param <E>
 *            the type of the elements
 */
public interface Triggering<E> {

    /**
     * Adds the given action to the triggers, linking it to the operation.
     * Whenever an implementation performs a given {@link TriggeringOperation},
     * the relevant {@link Consumer}s should be called.
     * 
     * @param trigger
     *            the action to perform
     */
    void addTrigger(Trigger<E> trigger);
}
