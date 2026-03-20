package project2;
/**
 * Major enum. code and school.
 * @author Dongwook Won
 */
public enum Major {
    CS("CS", "School of Arts & Sciences"),
    ECE("ECE", "School of Engineering"),
    MATH("MATH", "School of Arts & Sciences"),
    ITI("ITI", "School of Communication and Information"),
    BAIT("BAIT", "Rutgers Business School");

    private final String code;
    private final String school;

    Major(String code, String school) {
        this.code = code;
        this.school = school;
    }


    /** @return code */
    public String getCode() {
         return code; 
    }
    /** @return school */
    public String getSchool() {
         return school; 
    }

    @Override
    public String toString() {
        return code + "," + school;
    }

    /**
     * @param s string like "cs" or "CS"
     * @return Major or null
     */
    public static Major fromString(String s) {
        if (s == null) {
            return null;
        }
        String u = s.trim().toUpperCase();
        for (Major m : values()) {
            if (m.code.equals(u)) {
                return m;
            }
        }
        return null;
    }
}
