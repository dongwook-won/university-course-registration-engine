package project2;

import org.junit.Test;
import static org.junit.Assert.*;
import util.Date;

/**
 * JUnit tests for TriState.tuition()
 * @author Dongwook Won
 */
public class TristateTest {

    @Test
    public void testTuition_fullTimeNY() {
        Profile p = new Profile("Seojun", "Kang", new Date(4, 17, 1998));
        TriState t = new TriState(p, Major.MATH, 111, "NY");
        assertEquals(35649.0, t.tuition(12), 0.01);
    }

    @Test
    public void testTuition_partTime() {
        Profile p = new Profile("Doyoon", "Song", new Date(11, 9, 2001));
        TriState t = new TriState(p, Major.CS, 15, "CT");
        assertEquals(12403.50, t.tuition(9), 0.01);
    }
}
