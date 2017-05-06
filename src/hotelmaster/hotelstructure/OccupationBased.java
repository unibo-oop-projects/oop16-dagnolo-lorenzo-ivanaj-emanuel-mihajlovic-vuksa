package hotelmaster.hotelstructure;

import java.util.Set;

import com.google.common.collect.ImmutableSet;

import hotelmaster.exceptions.OccupiedRoomException;

/**
 * A structure which contains occupations. This is either a Stay or a Room.
 */
public class OccupationBased {
    private final Set<Occupation> occupations;

    OccupationBased(final Set<Occupation> occupations) {
        this.occupations = occupations;
    }

    /**
     * Adds an occupation to the set of occupations.
     * 
     * @param occ
     *            the occupation to be added
     * @throws OccupiedRoomException
     *             the occupation's dates are conflicting with an already
     *             existing occupation
     */
    protected void addOccupation(final Occupation occ) throws OccupiedRoomException {
        for (final Occupation other : occupations) {
            if (other.getStay().getDates().overlaps(occ.getStay().getDates())) {
                throw new OccupiedRoomException();
            }
        }
        occupations.add(occ);
    }

    /**
     * Removes an occupation from the set of occupations.
     * 
     * @param occ
     *            the occupation to be removed
     * @throws IllegalArgumentException
     *             the occupation does not exist
     */
    protected void removeOccupation(final Occupation occ) throws IllegalArgumentException {
        if (!occupations.remove(occ)) {
            throw new IllegalArgumentException("The given Occupation does not exist");
        }
    }

    /**
     * Returns a snapshot of the occupations at the time of the function call.
     * 
     * @return the occupations
     */
    protected Set<Occupation> getOccupations() {
        return ImmutableSet.copyOf(occupations);
    }
}
