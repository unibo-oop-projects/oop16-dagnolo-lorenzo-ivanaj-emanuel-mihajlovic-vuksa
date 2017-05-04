package hotelmaster.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.time.LocalDate;

import hotelmaster.utility.time.FixedPeriod;

/**
 * Tests for the FixedPeriod class.
 */
public class FixedPeriodTest {
    // CHECKSTYLE:OFF: checkstyle:magicnumber
    /**
     * Check if the duration is correct.
     */
    @org.junit.Test
    public void duration() {
        final FixedPeriod dates = FixedPeriod.of(LocalDate.ofYearDay(2, 1), LocalDate.ofYearDay(3, 1));
        System.out.println(dates.getTotalDays());
        assertEquals(dates.getTotalDays(), 365);
    }

    /**
     * Check if the overlaps function works correctly.
     */
    @org.junit.Test
    public void overlaps() {
        final FixedPeriod base = FixedPeriod.of(LocalDate.ofYearDay(2, 1), LocalDate.ofYearDay(5, 1));
        FixedPeriod varying;
        varying = FixedPeriod.of(LocalDate.ofYearDay(0, 1), LocalDate.ofYearDay(1, 1));
        assertFalse(base.overlaps(varying));
        assertFalse(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(1, 1), LocalDate.ofYearDay(2, 1));
        assertTrue(base.overlaps(varying));
        assertTrue(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(2, 1), LocalDate.ofYearDay(3, 1));
        assertTrue(base.overlaps(varying));
        assertTrue(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(3, 1), LocalDate.ofYearDay(4, 1));
        assertTrue(base.overlaps(varying));
        assertTrue(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(4, 1), LocalDate.ofYearDay(5, 1));
        assertTrue(base.overlaps(varying));
        assertTrue(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(5, 1), LocalDate.ofYearDay(6, 1));
        assertTrue(base.overlaps(varying));
        assertTrue(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(6, 1), LocalDate.ofYearDay(7, 1));
        assertFalse(base.overlaps(varying));
        assertFalse(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(1, 1), LocalDate.ofYearDay(3, 1));
        assertTrue(base.overlaps(varying));
        assertTrue(varying.overlaps(base));
        varying = FixedPeriod.of(LocalDate.ofYearDay(3, 1), LocalDate.ofYearDay(6, 1));
        assertTrue(base.overlaps(varying));
        assertTrue(varying.overlaps(base));
    }
    // CHECKSTYLE:ON: checkstyle:magicnumber
}
