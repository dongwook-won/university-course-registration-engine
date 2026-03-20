package project2;

/**
 * International student. Can be study abroad or not.
 * @author Dongwook Won
 */
public class International extends NonResident {
    private boolean isStudyAbroad;

    public static final double ADMIN_FEE = 500;
    public static final double HEALTH_INSURANCE = 2650;

    /**
     * @param profile profile
     * @param major major
     * @param creditCompleted credits completed
     * @param isStudyAbroad true if study abroad
     */
    public International(Profile profile, Major major, int creditCompleted, boolean isStudyAbroad) {
        super(profile, major, creditCompleted);
        this.isStudyAbroad = isStudyAbroad;
    }

    /** @return true if study abroad */
    public boolean isStudyAbroad() { return isStudyAbroad; }

    /**
     * @param creditsEnrolled credits enrolled
     * @return tuition (study abroad pays different)
     */
    @Override
    public double tuition(int creditsEnrolled) {
        if (isStudyAbroad) {
            return UNIV_FEE_FT + HEALTH_INSURANCE + ADMIN_FEE;
        }
        double t = super.tuition(creditsEnrolled) + ADMIN_FEE + HEALTH_INSURANCE;
        return t;
    }

    @Override
    public String getAddTypeString() {
        return isStudyAbroad ? "International study abroad" : "International";
    }

    @Override
    public String getListTypeString() {
        return isStudyAbroad ? "international:study abroad" : "international";
    }
}
