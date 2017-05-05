package hotelmaster.utility.time;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

/**
 * A period of time with fixed beginning and end.
 */
public class FixedPeriodImpl implements FixedPeriod {

    private final LocalDate beginning;
    private final LocalDate end;

    FixedPeriodImpl(final LocalDate beginningInclusive, final LocalDate endExclusive) throws IllegalArgumentException {
        if (beginningInclusive.isAfter(endExclusive)) {
            throw new IllegalArgumentException("Starting date must be before ending date.");
        }
        if (beginningInclusive.isEqual(endExclusive)) {
            throw new IllegalArgumentException("The dates must be different.");
        }
        this.beginning = beginningInclusive;
        this.end = endExclusive;
    }

    @Override
    public LocalDate getBeginning() {
        return this.beginning;
    }

    @Override
    public LocalDate getEnd() {
        return this.end;
    }

    @Override
    public Period getDuration() {
        return Period.between(beginning, end);
    }

    @Override
    public long getTotalDays() {
        return ChronoUnit.DAYS.between(beginning, end);
    }

    @Override
    public boolean overlaps(final FixedPeriod other) {
        /*
         * By getting the earliest beginning and the latest end between the two
         * FixedPeriod objects, we can determine their total overlapping amount
         * of days. If the sum of the FixedPeriod individual objects' amount of
         * days is equal to or longer than this overlapped length, then the
         * FixedPeriod objects overlap with each other.
         */
        final LocalDate earliestBeginning = this.getBeginning().isBefore(other.getBeginning()) ? this.getBeginning()
                : other.getBeginning();
        final LocalDate latestEnd = this.getEnd().isAfter(other.getEnd()) ? this.getEnd() : other.getEnd();
        return FixedPeriod.of(earliestBeginning, latestEnd).getTotalDays() <= this.getTotalDays()
                + other.getTotalDays();
    }
}
