package project2;

/**
 * Tri-state student (NY or CT). Gets tuition discount.
 * @author Dongwook Won
 */
public class TriState extends NonResident {
    private String state;

    public static final double NY_DISCOUNT = 4000;
    public static final double CT_DISCOUNT = 5000;

    /**
     * @param profile profile
     * @param major major
     * @param creditCompleted credits completed
     * @param state NY or CT
     */
    public TriState(Profile profile, Major major, int creditCompleted, String state) {
        super(profile, major, creditCompleted);
        this.state = state;
    }

    /** @return state (NY or CT) */
    public String getState() { return state; }

    /**
     * @param creditsEnrolled credits enrolled
     * @return tuition with NY/CT discount
     */
    @Override
    public double tuition(int creditsEnrolled) {
        double t = super.tuition(creditsEnrolled);
        if (creditsEnrolled >= FULL_TIME_CREDITS) {
            if ("NY".equals(state)) t -= NY_DISCOUNT;
            else if ("CT".equals(state)) t -= CT_DISCOUNT;
        }
        return t;
    }

    @Override
    public String getAddTypeString() { return "Tristate: " + state; }

    @Override
    public String getListTypeString() { return "tri-state:" + state; }
}
