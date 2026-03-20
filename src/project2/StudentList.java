package project2;

import util.List;
import util.Sort;

/**
 * List of students. getStudent by profile, print sorted.
 * @author Dongwook Won
 */
public class StudentList extends List<Student> {

    public StudentList() {
        super();
    }

    /**
     * @param profile profile to find
     * @return student with that profile or null
     */
    public Student getStudent(Profile profile) {
        for (int i = 0; i < size(); i++) {
            Student s = get(i);
            if (s.getProfile().equals(profile)) return s;
        }
        return null;
    }

    public void print() {
        Sort.sort(this);
        System.out.println("* Student list ordered by last, first name, DOB *");
        for (int i = 0; i < size(); i++) {
            System.out.println(get(i));
        }
        System.out.println("* end of list **");
    }
}
