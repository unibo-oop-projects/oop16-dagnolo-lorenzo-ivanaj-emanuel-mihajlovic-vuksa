package hotelmaster.database.utilities;

import hotelmaster.utility.time.FixedPeriod;
/**
 * Hotel statistic.
 *
 */
public interface StatisticUtilities {
    /**
     * Get the total revenue in a range of dates.
     * @param period the period
     * @return the total revenue of this period
     */
    int getTotalEarnings(FixedPeriod period);

}