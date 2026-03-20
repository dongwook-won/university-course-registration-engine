package project2;

import util.Date;

/**
 * Profile: first name, last name, date of birth. Used for comparing students.
 * @author Dongwook Won
 */
public class Profile implements Comparable<Profile>{
    private String fname;
    private String lname;
    private Date dob;

    /**
     * @param fname first name
     * @param lname last name
     * @param dob date of birth
     */
    public Profile(String fname, String lname, Date dob) {
        this.fname = fname;
        this.lname = lname;
        this.dob = dob;
    }

    /** @return first name */
    public String getFname() {
         return fname; 
    }
    /** @return last name */
    public String getLname() {
         return lname; 
    }
    /** @return date of birth */
    public Date getDob() {
         return dob; 
    }

    /**
     * @param obj other object
     * @return true if same profile
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Profile)) {
            return false;
        }
        Profile p = (Profile) obj;
        return lname.equalsIgnoreCase(p.lname) && fname.equalsIgnoreCase(p.fname) && dob.equals(p.dob);
    }

    /** @return string like [fname lname dob] */
    @Override
    public String toString() {
        return "[" + fname + " " + lname + " " + dob + "]";
    }

    /**
     * Compare by lname, then fname, then dob.
     * @param p other profile
     * @return -1, 0, or 1
     */
    @Override
    public int compareTo(Profile p) {
        int result = lname.compareToIgnoreCase(p.lname);
        if (result != 0) {
            return result < 0 ? -1 : 1;
        }
        result = fname.compareToIgnoreCase(p.fname);
        if (result != 0) {
            return result < 0 ? -1 : 1;
        }
        result = dob.compareTo(p.dob);
        return result == 0 ? 0 : (result < 0 ? -1 : 1);
    }
}
