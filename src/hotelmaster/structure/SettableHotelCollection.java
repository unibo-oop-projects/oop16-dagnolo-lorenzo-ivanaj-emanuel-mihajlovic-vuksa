package hotelmaster.structure;

/**
 * A {@link HotelCollection} whose elements can be set after being added.
 * 
 * @param <E>
 *            the type of the elements
 */
public interface SettableHotelCollection<E extends HotelEntity> extends HotelCollection<E> {

    /**
     * Set a given existing element to a new value. This only uses oldValues'
     * setters by feeding it newValues' getters.
     * 
     * @param oldValues
     *            the old values
     * @param newValues
     *            the new values
     * @return the given element is not in this collection
     */
    boolean setElement(E oldValues, E newValues);
}
