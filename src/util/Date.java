package util;

import java.util.Calendar;

/**
 * Date class. Stores month, day, year and checks if valid.
 * @author Dongwook Won
 */
public class Date implements Comparable<Date> {
    private int year;
    private int month;
    private int day;

    public static final int QUADRENNIAL = 4;
    public static final int CENTENNIAL = 100;
    public static final int QUATERCENTENNIAL = 400;
    public static final int JAN = Calendar.JANUARY + 1;
    public static final int FEB = Calendar.FEBRUARY + 1;
    public static final int MAR = Calendar.MARCH + 1;
    public static final int APR = Calendar.APRIL + 1;
    public static final int MAY = Calendar.MAY + 1;
    public static final int JUN = Calendar.JUNE + 1;
    public static final int JUL = Calendar.JULY + 1;
    public static final int AUG = Calendar.AUGUST + 1;
    public static final int SEP = Calendar.SEPTEMBER + 1;
    public static final int OCT = Calendar.OCTOBER + 1;
    public static final int NOV = Calendar.NOVEMBER + 1;
    public static final int DEC = Calendar.DECEMBER + 1;

    /**
     * @param month month 1-12
     * @param day day
     * @param year year
     */
    public Date(int month, int day, int year) {
        this.month = month;
        this.day = day;
        this.year = year;
    }

    /** @return true if this date is valid */
    public boolean isValid() {
        if (month < JAN || month > DEC) {
            return false;
        }
        if (day < 1) {
            return false;
        }
        int daysInMonth = daysInThisMonth(month, year);
        if (day > daysInMonth) {
            return false;
        }
        return true;
    }

    private int daysInThisMonth(int m, int y) {
        if (m == JAN || m == MAR || m == MAY || m == JUL || m == AUG || m == OCT || m == DEC)
            return 31;
        if (m == APR || m == JUN || m == SEP || m == NOV) {
            return 30;
        }
        if (m == FEB) {
            if (isLeap(y)) return 29;
            return 28;
        }
        return 0;
    }

    /** @param y year
     *  @return true if leap year */
    public static boolean isLeap(int y) {
        boolean by4 = (y % QUADRENNIAL == 0);
        boolean by100 = (y % CENTENNIAL == 0);
        boolean by400 = (y % QUATERCENTENNIAL == 0);
        if (!by4) {
            return false;
        }
        if (by100 && !by400) {
            return false;
        }
        return true;
    }

    /** @return true if date is today or in the future */
    public boolean isTodayOrFuture() {
        Calendar cal = Calendar.getInstance();
        int ty = cal.get(Calendar.YEAR);
        int tm = cal.get(Calendar.MONTH) + 1;
        int td = cal.get(Calendar.DAY_OF_MONTH);
        if (year > ty) {
            return true;
        }
        if (year < ty) {
            return false;
        }
        if (month > tm) {
            return true;
        }
        if (month < tm) {
            return false;
        }
        return day >= td;
    }

    /** @return age in years */
    public int getAge() {
        Calendar cal = Calendar.getInstance();
        int ty = cal.get(Calendar.YEAR);
        int tm = cal.get(Calendar.MONTH) + 1;
        int td = cal.get(Calendar.DAY_OF_MONTH);
        int age = ty - year;
        if (tm < month) {
            age--;
        } else if (tm == month && td < day) {
            age--;
        }
        return age;
    }

    /** @return year */
    public int getYear() { return year; }
    /** @return month */
    public int getMonth() { return month; }
    /** @return day */
    public int getDay() { return day; }

    /**
     * @param obj object to compare
     * @return true if same date
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Date)) {
            return false;
        }
        Date d = (Date) obj;
        return year == d.year && month == d.month && day == d.day;
    }

    /** @return date as month/day/year */
    @Override
    public String toString() {
        return month + "/" + day + "/" + year;
    }

    /**
     * @param d other date
     * @return comparison result
     */
    @Override
    public int compareTo(Date d) {
        if (year != d.year) {
            return Integer.compare(year, d.year);
        }
        if (month != d.month) {
            return Integer.compare(month, d.month);
        }
        return Integer.compare(day, d.day);
    }
}
