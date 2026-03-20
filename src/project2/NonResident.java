package project2;

/**
 * Non-resident student. Base for TriState and International.
 * @author Dongwook Won
 */
public class NonResident extends Student {

    public static final int FULL_TIME_CREDITS = 12;
    public static final int MAX_CREDITS = 20;
    public static final double TUITION_FT = 35758;
    public static final double UNIV_FEE_FT = 3891;
    public static final double CREDIT_RATE = 1162;
    public static final double FEE_PT_RATE = 0.5;
    public static final int EXCESS_CREDITS_THRESHOLD = 16;

    /**
     * @param profile profile
     * @param major major
     * @param creditCompleted credits completed
     */
    public NonResident(Profile profile, Major major, int creditCompleted) {
        super(profile, major, creditCompleted);
    }

    @Override
    public double tuition(int creditsEnrolled) {
        if (creditsEnrolled >= FULL_TIME_CREDITS) {
            double t = TUITION_FT + UNIV_FEE_FT;
            if (creditsEnrolled > EXCESS_CREDITS_THRESHOLD) {
                t += CREDIT_RATE * (creditsEnrolled - EXCESS_CREDITS_THRESHOLD);
            }
            return t;
        } else {
            return CREDIT_RATE * creditsEnrolled + UNIV_FEE_FT * FEE_PT_RATE;
        }
    }

    @Override
    public String getAddTypeString() { return "Noresident"; }

    @Override
    public String getListTypeString() { return "non-resident"; }
}
