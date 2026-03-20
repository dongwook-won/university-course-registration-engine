package project2;

import org.junit.Test;
import static org.junit.Assert.*;
import util.Date;

/**
 * JUnit tests for Profile.compareTo()
 * @author Dongwook Won
 */
public class ProfileTest {

    @Test
    public void testCompareTo_parkVsKim() {
        Date d = new Date(5, 19, 1999);
        Profile a = new Profile("Minji", "Park", d);
        Profile b = new Profile("Joon", "Kim", d);
        assertTrue(a.compareTo(b) > 0);
    }

    @Test
    public void testCompareTo_kimVsPark() {
        Date d = new Date(5, 19, 1999);
        Profile a = new Profile("Minji", "Park", d);
        Profile b = new Profile("Joon", "Kim", d);
        assertTrue(b.compareTo(a) < 0);
    }

    @Test
    public void testCompareTo_same() {
        Date d = new Date(5, 19, 1999);
        Profile a = new Profile("Minji", "Park", d);
        Profile c = new Profile("Minji", "Park", d);
        assertEquals(0, a.compareTo(c));
    }

    @Test
    public void testCompareTo_laterDob() {
        Date d = new Date(5, 19, 1999);
        Profile a = new Profile("Minji", "Park", d);
        Profile dLater = new Profile("Minji", "Park", new Date(11, 3, 2001));
        assertTrue(a.compareTo(dLater) < 0);
    }

    @Test
    public void testCompareTo_earlierDob() {
        Date d = new Date(5, 19, 1999);
        Profile a = new Profile("Minji", "Park", d);
        Profile dBefore = new Profile("Minji", "Park", new Date(2, 14, 1997));
        assertTrue(a.compareTo(dBefore) > 0);
    }

    @Test
    public void testCompareTo_sooyoungVsMinji() {
        Date d = new Date(5, 19, 1999);
        Profile a = new Profile("Minji", "Park", d);
        Profile a2 = new Profile("Sooyoung", "Park", d);
        assertTrue(a2.compareTo(a) > 0);
    }

    @Test
    public void testCompareTo_aeriVsMinji() {
        Date d = new Date(5, 19, 1999);
        Profile a = new Profile("Minji", "Park", d);
        Profile a3 = new Profile("Aeri", "Park", d);
        assertTrue(a3.compareTo(a) < 0);
    }
}
