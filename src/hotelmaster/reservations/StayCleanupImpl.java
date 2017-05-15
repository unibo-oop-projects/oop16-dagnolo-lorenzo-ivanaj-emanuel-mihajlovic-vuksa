package hotelmaster.reservations;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import hotelmaster.structure.ModifiableHotel;

/**
 * A basic implementation of StayCleanup.
 */
public class StayCleanupImpl implements StayCleanup {

    private final ScheduledExecutorService scheduler;

    StayCleanupImpl(final LocalTime callTime) {
        final long delay = ChronoUnit.MINUTES.between(LocalTime.now(), callTime);
        scheduler = Executors.newScheduledThreadPool(1);
        scheduler.schedule(() -> {
            final Set<ModifiableStay> toRemove = ModifiableHotel.instance().getStays().stream()
                    .filter(stay -> stay.getState() == StayState.INACTIVE
                            && stay.getDates().getBeginning().isAfter(LocalDate.now()))
                    .collect(Collectors.toSet());
            for (final ModifiableStay stay : toRemove) {
                final StayManager manager = stay.getStayManager();
                if (manager instanceof InactiveStayManager) {
                    ((InactiveStayManager) manager).cancel();
                }
            }
            ModifiableHotel.instance().activateStayCleanupTimer(callTime);
        }, delay, TimeUnit.MINUTES);
    }

    @Override
    public void abort() {
        scheduler.shutdown();
    }
}
