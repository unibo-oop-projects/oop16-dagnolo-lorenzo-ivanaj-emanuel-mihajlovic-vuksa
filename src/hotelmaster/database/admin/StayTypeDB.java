package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.exceptions.RoomRemovalException;
import hotelmaster.pricing.StayTypePriceDescriber;

/**
 * Manages the operations with the types of stay (administrator level).
 */
public interface StayTypeDB {

    /**
     * Insert a new {@link StayTypePriceDescriber} into the database.
     * @param stay the {@link StayTypePriceDescriber} to be created
     * @throws IllegalArgumentException if this type already exists
     */
    void createStayType(StayTypePriceDescriber stay) throws IllegalArgumentException;

    /**
     * Remove an existing {@link StayTypePriceDescriber} from the database.
     * @param type the {@link StayTypePriceDescriber} to be removed
     * @throws RoomRemovalException if this type cannot be removed
     */
    void removeStayType(StayTypePriceDescriber type) throws RoomRemovalException;

    /**
     * Modify the price of an existing {@link StayTypePriceDescriber} in the database.
     * @param type the {@link StayTypePriceDescriber} to be modified
     * @throws SQLException if a database access error occurs
     */
    void modifyPriceOfStay(StayTypePriceDescriber type) throws SQLException;

}