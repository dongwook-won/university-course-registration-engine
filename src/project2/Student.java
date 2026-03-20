package project2;

import util.Date;

/**
 * Abstract student. Subclasses: Resident, NonResident (TriState, International).
 * @author Dongwook Won
 */
public abstract class Student implements Comparable<Student> {
    private Profile profile;
    private Major major;
    private int creditCompleted;

    public static final int SOPHOMORE_CREDITS = 30;
    public static final int JUNIOR_CREDITS = 60;
    public static final int SENIOR_CREDITS = 90;

    public Student(Profile profile, Major major, int creditCompleted) {
        this.profile = profile;
        this.major = major;
        this.creditCompleted = creditCompleted;
    }

    public Profile getProfile() { return profile; }
    public Major getMajor() { return major; }
    public int getCreditCompleted() { return creditCompleted; }

    public String getStanding() {
        if (creditCompleted >= SENIOR_CREDITS) {
            return "Senior";
        }
        if (creditCompleted >= JUNIOR_CREDITS) {
            return "Junior";
        }
        if (creditCompleted >= SOPHOMORE_CREDITS) {
            return "Sophomore";
        }
        return "Freshman";
    }

    /**
     * @param creditsEnrolled credits enrolled this semester
     * @return tuition amount
     */
    public abstract double tuition(int creditsEnrolled);

    /** @return type string for add message (e.g. Resident, Tristate: NY) */
    public abstract String getAddTypeString();

    /** @return type for list display (e.g. resident, tri-state:NY) */
    public abstract String getListTypeString();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Student)) {
            return false;
        }
        Student s = (Student) obj;
        return profile.equals(s.profile);
    }

    @Override
    public String toString() {
        String suffix = getListTypeString();
        return profile.toString() + " [" + major + "] credits earned: " + creditCompleted + " [" + getStanding() + "][" + suffix + "]";
    }

    @Override
    public int compareTo(Student s) {
        return profile.compareTo(s.profile);
    }
}
