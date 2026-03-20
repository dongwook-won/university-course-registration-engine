package project2;

/**
 * Resident student. Can have scholarship.
 * @author Dongwook Won
 */
public class Resident extends Student {
    private int scholarship;

    public static final int FULL_TIME_CREDITS = 12;
    public static final int MAX_CREDITS = 20;
    public static final double TUITION_FT = 14933;
    public static final double UNIV_FEE_FT = 3891;
    public static final double CREDIT_RATE = 482;
    public static final double FEE_PT_RATE = 0.5;
    public static final int SCHOLARSHIP_MAX = 10000;
    public static final int EXCESS_CREDITS_THRESHOLD = 16;

    /**
     * @param profile profile
     * @param major major
     * @param creditCompleted credits completed
     */
    public Resident(Profile profile, Major major, int creditCompleted) {
        super(profile, major, creditCompleted);
        this.scholarship = 0;
    }

    /** @return scholarship amount */
    public int getScholarship() { return scholarship; }
    /** @param amount scholarship amount */
    public void setScholarship(int amount) { this.scholarship = amount; }

    /**
     * @param creditsEnrolled credits enrolled
     * @return tuition amount
     */
    @Override
    public double tuition(int creditsEnrolled) {
        if (creditsEnrolled >= FULL_TIME_CREDITS) {
            double t = TUITION_FT + UNIV_FEE_FT;
            if (creditsEnrolled > EXCESS_CREDITS_THRESHOLD) {
                t += CREDIT_RATE * (creditsEnrolled - EXCESS_CREDITS_THRESHOLD);
            }
            return t - Math.min(scholarship, SCHOLARSHIP_MAX);
        } else {
            return CREDIT_RATE * creditsEnrolled + UNIV_FEE_FT * FEE_PT_RATE;
        }
    }

    @Override
    public String getAddTypeString() { return "Resident"; }

    @Override
    public String getListTypeString() { return "resident"; }

    @Override
    public String toString() {
        String s = super.toString();
        if (scholarship > 0) {
            s += " [scholarship: $" + String.format("%,d", scholarship) + "]";
        }
        return s;
    }
}
