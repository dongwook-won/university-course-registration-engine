package project2;

import org.junit.Test;
import static org.junit.Assert.*;
import util.Date;

/**
 * JUnit tests for Resident.tuition()
 * @author Dongwook Won
 */
public class ResidentTest {

    @Test
    public void testTuition_fullTime() {
        Profile p = new Profile("Chulsoo", "Kim", new Date(7, 11, 2000));
        Resident r = new Resident(p, Major.CS, 60);
        assertEquals(19788.0, r.tuition(18), 0.01);
    }

    @Test
    public void testTuition_fullTimeWithScholarship() {
        Profile p = new Profile("Younghee", "Park", new Date(9, 5, 2002));
        Resident r = new Resident(p, Major.ECE, 65);
        r.setScholarship(10000);
        assertEquals(9788.0, r.tuition(18), 0.01);
    }

    @Test
    public void testTuition_partTime() {
        Profile p = new Profile("Minsoo", "Jung", new Date(1, 23, 1994));
        Resident r = new Resident(p, Major.CS, 30);
        assertEquals(6283.5, r.tuition(9), 0.01);
    }
}
