package project2;

import util.List;
import util.Sort;

/**
 * Schedule: list of sections. Enroll/drop, getSection, print by classroom or course.
 * @author Dongwook Won
 */
public class Schedule extends List<Section> {

    public Schedule() {
        super();
    }

    /**
     * @param section section to enroll in
     * @param student student to add
     */
    public void enroll(Section section, Student student) {
        int pos = indexOf(section);
        if (pos >= 0) {
            get(pos).enroll(student);
        }
    }

    public void drop(Section section, Student student) {
        int pos = indexOf(section);
        if (pos >= 0) {
            get(pos).drop(student);
        }
    }

    /**
     * @param course course
     * @param period period 1-6
     * @return section or null
     */
    public Section getSection(Course course, int period) {
        for (int i = 0; i < size(); i++) {
            Section s = get(i);
            if (s.getCourse() == course && s.getPeriod() == period) {
                return s;
            }
        }
        return null;
    }

    public boolean teacherBusy(Instructor inst, int period) {
        for (int i = 0; i < size(); i++) {
            Section s = get(i);
            if (s.getInstructor() == inst && s.getPeriod() == period) {
                return true;
            }
        }
        return false;
    }

    public boolean roomUsed(Classroom room, int period) {
        for (int i = 0; i < size(); i++) {
            Section s = get(i);
            if (s.getClassroom() == room && s.getPeriod() == period) {
                return true;
            }
        }
        return false;
    }

    public int getNumSections() {
        return size();
    }

    public Section getAt(int i) {
        return get(i);
    }

    private int cmpLoc(Section a, Section b) {
        int r = a.getClassroom().getCampus().compareTo(b.getClassroom().getCampus());
        if (r != 0) {
            return r;
        }
        return a.getClassroom().getBuilding().compareTo(b.getClassroom().getBuilding());
    }

    public void printByClassroom() {
        for (int i = 0; i < size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < size(); j++) {
                if (cmpLoc(get(j), get(minIdx)) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Section tmp = get(i);
                set(i, get(minIdx));
                set(minIdx, tmp);
            }
        }
        System.out.println("* List of sections ordered by campus, building *");
        for (int i = 0; i < size(); i++) {
            get(i).print();
        }
        System.out.println("* end of list **");
    }

    public void printByCourse() {
        Sort.sort(this);
        System.out.println("* List of sections ordered by course name, section time *");
        for (int i = 0; i < size(); i++) {
            get(i).print();
        }
        System.out.println("* end of list *");
    }
}
