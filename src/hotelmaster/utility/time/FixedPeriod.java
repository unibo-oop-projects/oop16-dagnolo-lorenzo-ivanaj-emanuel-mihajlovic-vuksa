package hotelmaster.utility.time;

import java.time.LocalDate;
import java.time.Period;

/**
 * A period of time with fixed beginning and end.
 */
public interface FixedPeriod {

    /**
     * Get the beginning date of the period.
     * 
     * @return the date
     */
    LocalDate getBeginning();

    /**
     * Get the end date of the period.
     * 
     * @return the date
     */
    LocalDate getEnd();

    /**
     * Get the duration in days/months/years between the beginning and the end.
     * 
     * @return the period
     */
    Period getDuration();

    /**
     * Instantiate a new FixedPeriod from a beginning date and an end date.
     * Beginning date must be before the end date.
     * 
     * @param beginning
     *            the beginning of the FixedPeriod
     * @param end
     *            the end of the FixedPeriod
     * @return the new instanced FixedPeriod
     * @throws IllegalArgumentException
     *             the beginning date is after the end date
     */
    static FixedPeriod of(final LocalDate beginning, final LocalDate end) throws IllegalArgumentException {
        return new FixedPeriodImpl(beginning, end);
    }
}
