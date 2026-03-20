package project2;
/**
 * Course enum. code, credits, min standing, major-only.
 * @author Dongwook Won
 */
public enum Course {
    CS100("CS100", 4, "Freshman", null),
    CS200("CS200", 4, "Sophomore", null),
    CS300("CS300", 4, "Junior", Major.CS),
    CS400("CS400", 4, "Junior", Major.CS),
    CS442("CS442", 3, "Junior", null),
    PHY100("PHY100", 5, "Freshman", null),
    PHY200("PHY200", 5, "Sophomore", null),
    ECE300("ECE300", 4, "Junior", Major.ECE),
    ECE400("ECE400", 4, "Senior", Major.ECE),
    CCD("CCD", 4, "Freshman", null),
    HST("HST", 3, "Freshman", null);

    private final String code;
    private final int credits;
    private final String minStanding;
    private final Major majorOnly;

    Course(String code, int credits, String minStanding, Major majorOnly) {
        this.code = code;
        this.credits = credits;
        this.minStanding = minStanding;
        this.majorOnly = majorOnly;
    }
    /** @return code */
    public String getCode() { 
        return code; 
    }
    /** @return credits */
    public int getCredits() { 
        return credits; 
    }
    /** @return minimum standing */
    public String getMinStanding() { 
        return minStanding; 
    }
    /** @return major only */
    public Major getMajorOnly() {
         return majorOnly; 
    }

    /**
     * @param s course code string
     * @return Course or null
     */
    public static Course fromString(String s) {
        if (s == null) {
            return null;
        }
        String u = s.trim().toUpperCase();
        for (Course c : values()) {
            if (c.code.equals(u)) {
                return c;
            }
        }
        return null;
    }
}
