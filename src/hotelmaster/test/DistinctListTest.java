package hotelmaster.test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.List;

import hotelmaster.utility.collections.DistinctList;

/**
 * Tests for {@link DistinctList}.
 */
public class DistinctListTest {

    /**
     * 
     */
    @org.junit.Test
    public void distinctElements() {
        // CHECKSTYLE:OFF: checkstyle:magicnumber
        final DistinctList<Integer> list = new DistinctList<>();
        assertTrue(list.add(5));
        assertFalse(list.add(5));
        assertTrue(list.add(6));
        final List<Integer> other = new ArrayList<>();
        other.add(2);
        assertTrue(list.addAll(other));
        other.add(5);
        assertFalse(list.addAll(other));
        list.removeAll(other);
        assertTrue(list.addAll(other));
        // CHECKSTYLE:ON: checkstyle:magicnumber
    }
}
