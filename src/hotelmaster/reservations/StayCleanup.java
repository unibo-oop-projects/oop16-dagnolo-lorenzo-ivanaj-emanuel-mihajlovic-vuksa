package hotelmaster.reservations;

import java.time.LocalTime;

/**
 * Periodically cleans the inactive stays which are past their beginning date.
 * The cleanup happens the day after the stays' beginning. At the end of a
 * cleanup, the next cleanup should be automatically called.
 */
public interface StayCleanup {

    /**
     * Aborts this stay cleanup.
     */
    void abort();

    /**
     * Creates a new StayCleanup and sets it to run at the given time.
     * 
     * @param callTime
     *            the time at which to call the cleanup
     * @return the instance
     */
    static StayCleanup create(LocalTime callTime) {
        return new StayCleanupImpl(callTime);
    }
}
