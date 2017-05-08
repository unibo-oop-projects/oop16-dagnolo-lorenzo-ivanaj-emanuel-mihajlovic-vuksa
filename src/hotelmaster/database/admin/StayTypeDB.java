package hotelmaster.database.admin;

import java.sql.SQLException;

import hotelmaster.pricing.Percentage;
import hotelmaster.pricing.StayTypePriceDescriber;

/**
 * Manages the operations with the types of stay (administrator level).
 */
public interface StayTypeDB {

    /**
     * Insert a new {@link StayTypePriceDescriber} into the database.
     * @param stay the {@link StayTypePriceDescriber} to be created
     * @throws SQLException if a database access error occurs
     */
    void createStayType(StayTypePriceDescriber stay) throws SQLException;

    /**
     * Remove an existing {@link StayTypePriceDescriber} from the database.
     * @param type the {@link StayTypePriceDescriber} to be removed
     * @throws SQLException if a database access error occurs
     */
    void removeStayType(StayTypePriceDescriber type) throws SQLException;

    /**
     * Modify the price of an existing {@link StayTypePriceDescriber} in the database.
     * @param type the {@link StayTypePriceDescriber} to be modified
     * @param newPrice the new {@link Percentage} to be inserted
     * @throws SQLException if a database access error occurs
     */
    void modifyPriceOfStay(StayTypePriceDescriber type, Percentage newPrice) throws SQLException;

}