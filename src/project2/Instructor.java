package project2;

/**
 * Instructor enum. Nine faculty.
 * @author Dongwook Won
 */
public enum Instructor {
    PATEL, LIM, ZIMNES, HARPER, KAUR, TAYLOR, RAMESH, CERAVOLO, BROWN;

    /**
     * @param s name like "patel"
     * @return Instructor or null
     */
    public static Instructor fromString(String s) {
        if (s == null) {
            return null;
        }
        try {
            return valueOf(s.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
