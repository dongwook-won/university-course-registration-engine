package util;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit tests for Date.isValid()
 * @author Dongwook Won
 */
public class DateTest {

    @Test
    public void testIsValid_monthTooSmall() {
        Date d = new Date(0, 7, 1999);
        assertFalse(d.isValid());
    }

    @Test
    public void testIsValid_monthTooLarge() {
        Date d = new Date(13, 11, 2005);
        assertFalse(d.isValid());
    }

    @Test
    public void testIsValid_dayTooSmall() {
        Date d = new Date(11, 0, 2001);
        assertFalse(d.isValid());
    }

    @Test
    public void testIsValid_dayExceedsMonth() {
        Date d = new Date(2, 30, 1997);
        assertFalse(d.isValid());
    }

    @Test
    public void testIsValid_validDate() {
        Date d = new Date(7, 22, 1998);
        assertTrue(d.isValid());
    }

    @Test
    public void testIsValid_validLeapDay() {
        Date d = new Date(2, 29, 2000);
        assertTrue(d.isValid());
    }
}
