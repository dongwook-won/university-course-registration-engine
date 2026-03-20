package project2;
/**
 * Classroom enum. room number, building, campus.
 * @author Dongwook Won
 */
public enum Classroom {
    HIL114("HIL114", "Hill Center", "Busch"),
    ARC103("ARC103", "Allison Road Classroom", "Busch"),

    BEAUD("BEAUD", "Beck Hall", "Livingston"),
    TIL232("TIL232", "Tillett Hall", "Livingston"),
    AB2225("AB2225", "Academic Building", "College Avenue"),
    MU302("MU302", "Murray Hall", "College Avenue");

    private final String roomNumber;
    private final String building;
    private final String campus;

    Classroom(String roomNumber, String building, String campus) {
        this.roomNumber = roomNumber;
        this.building = building;
        this.campus = campus;
    }

    /** @return room number */
    public String getRoomNumber() {
         return roomNumber; 
    }
    /** @return building */
    public String getBuilding() {
         return building; 
    }
    /** @return campus */
    public String getCampus() { 
        return campus; 
    }

    @Override
    public String toString() {
        return "[" + roomNumber + ", " + building + ", " + campus + "]";
    }

    /**
     * @param s room number string
     * @return Classroom or null
     */
    public static Classroom fromString(String s) {
        if (s == null) {
            return null;
        }
        String u = s.trim().toUpperCase();
        for (Classroom c : values()) {
            if (c.roomNumber.equals(u)) {
                return c;
            }
        }
        return null;
    }
}
