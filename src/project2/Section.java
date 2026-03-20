package project2;

/**
 * One section of a course. Has roster (StudentList), time, instructor, classroom.
 * @author Dongwook Won
 */
public class Section implements Comparable<Section> {
    private static final int CAPACITY = 4;

    private Course course;
    private Instructor instructor;
    private Classroom classroom;
    private int time;
    private StudentList roster;

    private static final String[] START_TIMES = {
        "8:30", "10:20", "12:10", "14:00", "15:50", "17:40"
    };

    /**
     * @param course course
     * @param time period 1-6
     * @param instructor instructor
     * @param classroom room
     */
    public Section(Course course, int time, Instructor instructor, Classroom classroom) {
        this.course = course;
        this.time = time;
        this.instructor = instructor;
        this.classroom = classroom;
        this.roster = new StudentList();
    }

    public Course getCourse() { return course; }
    public Instructor getInstructor() { return instructor; }
    public Classroom getClassroom() { return classroom; }
    public int getPeriod() { return time; }
    public int getNumStudents() { return roster.size(); }

    public String getTimeString() {
        return START_TIMES[time - 1];
    }

    public void enroll(Student student) {
        if (!isFull()) {
            roster.add(student);
        }
    }

    public void drop(Student student) {
        roster.remove(student);
    }

    public boolean contains(Student student) {
        return roster.contains(student);
    }

    public boolean isFull() {
        return roster.size() >= CAPACITY;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Section)) {
            return false;
        }
        Section other = (Section) obj;
        return course == other.course && time == other.time;
    }

    @Override
    public int compareTo(Section other) {
        int r = course.getCode().compareTo(other.course.getCode());
        if (r != 0) {
            return r;
        }
        return Integer.compare(time, other.time);
    }

    @Override
    public String toString() {
        return "[" + course.getCode() + " " + getTimeString() + "] [" + instructor + "] " + classroom.toString();
    }

    public void print() {
        System.out.println(toString());
        if (roster.size() == 0) {
            System.out.println("\t**No students enrolled**");
        } else {
            System.out.println("\t**Roster**");
            for (int i = 0; i < roster.size(); i++) {
                System.out.println("\t" + roster.get(i).getProfile());
            }
        }
    }
}
