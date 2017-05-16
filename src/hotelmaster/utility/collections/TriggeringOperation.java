package hotelmaster.utility.collections;

/**
 * Monitorable colleciton operations.
 */
public enum TriggeringOperation {
    /**
     * An element has been added to the collection, through any function.
     */
    ADD,
    /**
     * An element has been removed from the collection, through any function
     * (for example: remove, removeIf, removeAll).
     */
    REMOVE
}
