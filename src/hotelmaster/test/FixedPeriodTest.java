package hotelmaster.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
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

    @org.junit.Test
    public void comparison() {
        final FixedPeriod base = FixedPeriod.of(LocalDate.ofYearDay(2, 1), LocalDate.ofYearDay(5, 1));
        FixedPeriod varying;
        varying = FixedPeriod.of(LocalDate.ofYearDay(0, 1), LocalDate.ofYearDay(1, 1));
        assertTrue("Base date should be greater than varying date", base.compareTo(varying) > 0);
        assertTrue("Varying date should be lesser than base date", varying.compareTo(base) < 0);
        assertFalse("Base and varying should not be the same", base.equals(varying));
        varying = FixedPeriod.of(LocalDate.ofYearDay(2, 1), LocalDate.ofYearDay(4, 1));
        assertTrue("Base date should be greater than varying date", base.compareTo(varying) > 0);
        assertTrue("Varying date should be lesser than base date", varying.compareTo(base) < 0);
        assertFalse("Base and varying should not be the same", base.equals(varying));
        varying = FixedPeriod.of(LocalDate.ofYearDay(2, 1), LocalDate.ofYearDay(5, 1));
        assertSame("Base and varying should be the same", base.compareTo(varying), 0);
        assertSame("Base and varying should be the same", varying.compareTo(base), 0);
        assertEquals("Base and varying should be the same", base, varying);
    }
    // CHECKSTYLE:ON: checkstyle:magicnumber
}
