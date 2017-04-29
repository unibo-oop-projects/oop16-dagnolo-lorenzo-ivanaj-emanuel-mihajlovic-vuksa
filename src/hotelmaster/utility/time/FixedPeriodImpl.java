package hotelmaster.utility.time;

import java.time.LocalDate;
import java.time.Period;

/**
 * A period of time with fixed beginning and end.
 */
public class FixedPeriodImpl implements FixedPeriod {

    private final LocalDate beginning;
    private final LocalDate end;

    FixedPeriodImpl(final LocalDate start, final LocalDate end) throws IllegalArgumentException {
        if (start.isAfter(end)) {
            throw new IllegalArgumentException("Starting date must be before ending date.");
        }
        this.beginning = start;
        this.end = end;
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

}
