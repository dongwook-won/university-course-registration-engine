package project2;

import org.junit.Test;
import static org.junit.Assert.*;
import util.Date;

/**
 * JUnit tests for International.tuition()
 * @author Dongwook Won
 */
public class InternationalTest {

    @Test
    public void testTuition_studyAbroad() {
        Profile p = new Profile("Jimin", "Oh", new Date(3, 12, 2003));
        International i = new International(p, Major.CS, 0, true);
        assertEquals(7041.0, i.tuition(12), 0.01);
    }

    @Test
    public void testTuition_notStudyAbroad() {
        Profile p = new Profile("Seoyeon", "Bae", new Date(10, 28, 1999));
        International i = new International(p, Major.ITI, 59, false);
        assertEquals(42799.0, i.tuition(12), 0.01);
    }
}
