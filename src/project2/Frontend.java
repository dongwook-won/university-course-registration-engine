package project2;

import util.Date;
import util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
import java.util.Scanner;
import java.util.StringTokenizer;

/**
 * Frontend: handles commands (L, AR, AN, AT, AI, R, S, PT, PG, O, C, E, D, PS, PL, PC, Q).
 * @author Dongwook Won
 */
public class Frontend {
    private StudentList studentList;
    private Schedule schedule;

    /** Constructor. Creates empty student list and schedule. */
    public Frontend() {
        studentList = new StudentList();
        schedule = new Schedule();
    }

    /** Reads commands from console until Q. */
    public void run() {
        System.out.println("Registration System is running.");
        System.out.println();
        Scanner sc = new Scanner(System.in);
        while (true) {
            String line = sc.nextLine();
            if (line == null) {
                break;
            }
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            if (handleLine(line)) {
                break;
            }
        }
        System.out.println("Registration System is terminated.");
    }

    private boolean handleLine(String line) {
        StringTokenizer tok = new StringTokenizer(line, " \t");
        if (!tok.hasMoreTokens()) {
            return false;
        }
        String cmd = tok.nextToken();

        if (cmd.equals("Q")) {
            return true;
        }

        if (cmd.equals("L")) {
            loadStudents();
            return false;
        }

        if (cmd.equals("AR")) {
            return addResident(tok);
        }
        if (cmd.equals("AN")) {
            return addNonResident(tok);
        }
        if (cmd.equals("AT")) {
            return addTriState(tok);
        }
        if (cmd.equals("AI")) {
            return addInternational(tok);
        }

        if (cmd.equals("R")) {
            Profile profile = readProfile(tok);
            if (profile == null) {
                return false;
            }
            Student student = studentList.getStudent(profile);
            if (student == null) {
                System.out.println(profile + " is not in the student list.");
                return false;
            }
            boolean inAny = false;
            for (int i = 0; i < schedule.getNumSections(); i++) {
                if (schedule.getAt(i).contains(student)) {
                    inAny = true;
                    break;
                }
            }
            if (inAny) {
                System.out.println(profile + " cannot be removed (enrolled in section).");
                return false;
            }
            studentList.remove(student);
            System.out.println(profile + " removed from the list.");
            return false;
        }

        if (cmd.equals("S")) {
            return setScholarship(tok);
        }

        if (cmd.equals("PT")) {
            return printTuition(tok);
        }

        if (cmd.equals("PG")) {
            return printGraduation(tok);
        }

        if (cmd.equals("O")) {
            return handleOpenSection(tok);
        }

        if (cmd.equals("C")) {
            return handleCloseSection(tok);
        }

        if (cmd.equals("E")) {
            return handleEnroll(tok);
        }

        if (cmd.equals("D")) {
            return handleDrop(tok);
        }

        if (cmd.equals("PS")) {
            if (studentList.size() == 0) {
                System.out.println("Student list is empty!");
                return false;
            }
            studentList.print();
            return false;
        }

        if (cmd.equals("PL")) {
            if (schedule.getNumSections() == 0) {
                System.out.println("Schedule is empty!");
                return false;
            }
            schedule.printByClassroom();
            return false;
        }

        if (cmd.equals("PC")) {
            if (schedule.getNumSections() == 0) {
                System.out.println("Schedule is empty!");
                return false;
            }
            schedule.printByCourse();
            return false;
        }

        System.out.println(cmd + " is an invalid command!");
        return false;
    }

    private void loadStudents() {
        try {
            Scanner fileSc = new Scanner(new File("data/students.txt"));
            while (fileSc.hasNextLine()) {
                String line = fileSc.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                StringTokenizer tok = new StringTokenizer(line, " \t");
                if (!tok.hasMoreTokens()) {
                    continue;
                }
                String type = tok.nextToken();
                Student s = parseStudentFromTokens(type, tok);
                if (s == null) {
                    continue;
                }
                if (studentList.contains(s)) {
                    System.out.println(s.getProfile() + " student is already in the list.");
                } else {
                    studentList.add(s);
                    System.out.println(s.getProfile() + "[" + s.getAddTypeString() + "] added to the list.");
                }
            }
            fileSc.close();
        } catch (FileNotFoundException e) {
            // no message per spec
        }
        System.out.println("student list loaded from the text file.");
    }

    private Student parseStudentFromTokens(String type, StringTokenizer tok) {
        try {
            if (!tok.hasMoreTokens()) {
                return null;
            }
            String fname = tok.nextToken();
            if (!tok.hasMoreTokens()) {
                return null;
            }
            String lname = tok.nextToken();
            if (!tok.hasMoreTokens()) {
                return null;
            }
            Date dob = toDate(tok.nextToken());
            if (dob == null || !dob.isValid()) {
                return null;
            }
            if (!tok.hasMoreTokens()) {
                return null;
            }
            Major major = Major.fromString(tok.nextToken());
            if (major == null) {
                return null;
            }
            if (!tok.hasMoreTokens()) {
                return null;
            }
            int credits = Integer.parseInt(tok.nextToken());
            if (credits < 0) {
                return null;
            }

            Profile profile = new Profile(fname, lname, dob);
            if ("R".equals(type)) {
                return new Resident(profile, major, credits);
            }
            if ("N".equals(type)) {
                return new NonResident(profile, major, credits);
            }
            if ("T".equals(type)) {
                if (!tok.hasMoreTokens()) {
                    return null;
                }
                String state = tok.nextToken();
                if (!"NY".equals(state) && !"CT".equals(state)) {
                    return null;
                }
                return new TriState(profile, major, credits, state);
            }
            if ("I".equals(type)) {
                if (!tok.hasMoreTokens()) {
                    return null;
                }
                String ab = tok.nextToken();
                boolean isStudyAbroad = "true".equalsIgnoreCase(ab);
                if (!"true".equalsIgnoreCase(ab) && !"false".equalsIgnoreCase(ab)) {
                    return null;
                }
                return new International(profile, major, credits, isStudyAbroad);
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }

    private boolean addResident(StringTokenizer tok) {
        try {
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String fname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String lname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String dateStr = tok.nextToken();
            Date dob = toDate(dateStr);
            if (dob == null || !dob.isValid()) {
                System.out.println("INVALID: " + dateStr + " is not a valid calendar date!");
                return false;
            }
            if (dob.isTodayOrFuture()) {
                System.out.println("INVALID: " + dateStr + " cannot be today or a future day.");
                return false;
            }
            if (dob.getAge() < 16) {
                System.out.println("INVALID: " + dateStr + " younger than 16 years old.");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String majorStr = tok.nextToken();
            Major major = Major.fromString(majorStr);
            if (major == null) {
                System.out.println("INVALID: " + majorStr + " major does not exist. ");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String credStr = tok.nextToken();
            int credits;
            try {
                credits = Integer.parseInt(credStr);
            } catch (NumberFormatException e) {
                System.out.println("INVALID: " + credStr + " is not an integer!");
                return false;
            }
            if (credits < 0) {
                System.out.println("INVALID: " + credits + " credit is negative!");
                return false;
            }
            Profile profile = new Profile(fname, lname, dob);
            Resident student = new Resident(profile, major, credits);
            if (studentList.contains(student)) {
                System.out.println(profile + " student is already in the list.");
                return false;
            }
            studentList.add(student);
            System.out.println(profile + "[" + student.getAddTypeString() + "] added to the list.");
        } catch (Exception e) {
            System.out.println("Missing data tokens.");
        }
        return false;
    }

    private boolean addNonResident(StringTokenizer tok) {
        try {
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String fname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String lname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String dateStr = tok.nextToken();
            Date dob = toDate(dateStr);
            if (dob == null || !dob.isValid()) {
                System.out.println("INVALID: " + dateStr + " is not a valid calendar date!");
                return false;
            }
            if (dob.isTodayOrFuture()) {
                System.out.println("INVALID: " + dateStr + " cannot be today or a future day.");
                return false;
            }
            if (dob.getAge() < 16) {
                System.out.println("INVALID: " + dateStr + " younger than 16 years old.");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String majorStr = tok.nextToken();
            Major major = Major.fromString(majorStr);
            if (major == null) {
                System.out.println("INVALID: " + majorStr + " major does not exist. ");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String credStr = tok.nextToken();
            int credits;
            try {
                credits = Integer.parseInt(credStr);
            } catch (NumberFormatException e) {
                System.out.println("INVALID: " + credStr + " is not an integer!");
                return false;
            }
            if (credits < 0) {
                System.out.println("INVALID: " + credits + " credit is negative!");
                return false;
            }
            Profile profile = new Profile(fname, lname, dob);
            NonResident student = new NonResident(profile, major, credits);
            if (studentList.contains(student)) {
                System.out.println(profile + " student is already in the list.");
                return false;
            }
            studentList.add(student);
            System.out.println(profile + "[" + student.getAddTypeString() + "] added to the list.");
        } catch (Exception e) {
            System.out.println("Missing data tokens.");
        }
        return false;
    }

    private boolean addTriState(StringTokenizer tok) {
        try {
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String fname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String lname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String dateStr = tok.nextToken();
            Date dob = toDate(dateStr);
            if (dob == null || !dob.isValid()) {
                System.out.println("INVALID: " + dateStr + " is not a valid calendar date!");
                return false;
            }
            if (dob.isTodayOrFuture()) {
                System.out.println("INVALID: " + dateStr + " cannot be today or a future day.");
                return false;
            }
            if (dob.getAge() < 16) {
                System.out.println("INVALID: " + dateStr + " younger than 16 years old.");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String majorStr = tok.nextToken();
            Major major = Major.fromString(majorStr);
            if (major == null) {
                System.out.println("INVALID: " + majorStr + " major does not exist. ");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String credStr = tok.nextToken();
            int credits;
            try {
                credits = Integer.parseInt(credStr);
            } catch (NumberFormatException e) {
                System.out.println("INVALID: " + credStr + " is not an integer!");
                return false;
            }
            if (credits < 0) {
                System.out.println("INVALID: " + credits + " credit is negative!");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String state = tok.nextToken();
            if (!"NY".equals(state) && !"CT".equals(state)) {
                System.out.println(state + ": Invalid state code.");
                return false;
            }
            Profile profile = new Profile(fname, lname, dob);
            TriState student = new TriState(profile, major, credits, state);
            if (studentList.contains(student)) {
                System.out.println(profile + " student is already in the list.");
                return false;
            }
            studentList.add(student);
            System.out.println(profile + "[" + student.getAddTypeString() + "] added to the list.");
        } catch (Exception e) {
            System.out.println("Missing data tokens.");
        }
        return false;
    }

    private boolean addInternational(StringTokenizer tok) {
        try {
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String fname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String lname = tok.nextToken();
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String dateStr = tok.nextToken();
            Date dob = toDate(dateStr);
            if (dob == null || !dob.isValid()) {
                System.out.println("INVALID: " + dateStr + " is not a valid calendar date!");
                return false;
            }
            if (dob.isTodayOrFuture()) {
                System.out.println("INVALID: " + dateStr + " cannot be today or a future day.");
                return false;
            }
            if (dob.getAge() < 16) {
                System.out.println("INVALID: " + dateStr + " younger than 16 years old.");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String majorStr = tok.nextToken();
            Major major = Major.fromString(majorStr);
            if (major == null) {
                System.out.println("INVALID: " + majorStr + " major does not exist. ");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String credStr = tok.nextToken();
            int credits;
            try {
                credits = Integer.parseInt(credStr);
            } catch (NumberFormatException e) {
                System.out.println("INVALID: " + credStr + " is not an integer!");
                return false;
            }
            if (credits < 0) {
                System.out.println("INVALID: " + credits + " credit is negative!");
                return false;
            }
            if (!tok.hasMoreTokens()) { System.out.println("Missing data tokens."); return false; }
            String ab = tok.nextToken();
            boolean isStudyAbroad = "true".equalsIgnoreCase(ab);
            if (!"true".equalsIgnoreCase(ab) && !"false".equalsIgnoreCase(ab)) {
                System.out.println("Missing data tokens.");
                return false;
            }
            Profile profile = new Profile(fname, lname, dob);
            International student = new International(profile, major, credits, isStudyAbroad);
            if (studentList.contains(student)) {
                System.out.println(profile + " student is already in the list.");
                return false;
            }
            studentList.add(student);
            System.out.println(profile + "[" + student.getAddTypeString() + "] added to the list.");
        } catch (Exception e) {
            System.out.println("Missing data tokens.");
        }
        return false;
    }

    private boolean setScholarship(StringTokenizer tok) {
        Profile profile = readProfile(tok);
        if (profile == null) {
            return false;
        }
        Student student = studentList.getStudent(profile);
        if (student == null) {
            System.out.println(profile + " is not in the student list.");
            return false;
        }
        if (!(student instanceof Resident)) {
            System.out.println(profile + " is a non-resident not eligible for the scholarship.");
            return false;
        }
        if (!tok.hasMoreTokens()) {
            System.out.println("Missing data tokens.");
            return false;
        }
        String amountStr = tok.nextToken();
        int amount;
        try {
            amount = Integer.parseInt(amountStr);
        } catch (NumberFormatException e) {
            System.out.println("INVALID: amount is not an integer.");
            return false;
        }
        if (amount < 0 || amount > 10000) {
            System.out.println("INVALID: scholarship amount cannot be 0 or negative or greater than $10,000.");
            return false;
        }
        Resident res = (Resident) student;
        int enrolled = 0;
        for (int i = 0; i < schedule.getNumSections(); i++) {
            if (schedule.getAt(i).contains(student)) {
                enrolled += schedule.getAt(i).getCourse().getCredits();
            }
        }
        if (enrolled < 12) {
            System.out.println(profile + " enrolled less than 12 credits, not eligible for the scholarship.");
            return false;
        }
        res.setScholarship(amount);
        System.out.println("Scholarship $" + String.format("%,d", amount) + " updated for " + profile);
        return false;
    }

    private boolean printTuition(StringTokenizer tok) {
        if (schedule.getNumSections() == 0) {
            System.out.println("Schedule is empty!");
            return false;
        }
        util.Sort.sort(studentList);
        DecimalFormat df = new DecimalFormat("#,##0.00");
        System.out.println("* Tuition dues ordered by student. *");
        for (int i = 0; i < studentList.size(); i++) {
            Student student = studentList.get(i);
            List<Section> enrolled = new List<>();
            for (int j = 0; j < schedule.getNumSections(); j++) {
                Section sec = schedule.getAt(j);
                if (sec.contains(student)) {
                    enrolled.add(sec);
                }
            }
            int creditsEnrolled = 0;
            for (int j = 0; j < enrolled.size(); j++) {
                creditsEnrolled += enrolled.get(j).getCourse().getCredits();
            }
            System.out.println(student.getProfile() + "[" + student.getAddTypeString() + "]");
            if (enrolled.size() == 0) {
                if (student instanceof International && !((International) student).isStudyAbroad()) {
                    System.out.println("\t\t**International student must enroll at least 12 credits.");
                } else {
                    System.out.println("\t\t**not enrolled.");
                }
            } else if (student instanceof International && !((International) student).isStudyAbroad() && creditsEnrolled < 12) {
                for (int j = 0; j < enrolled.size(); j++) {
                    Section sec = enrolled.get(j);
                    System.out.println("\t\t" + sec.getCourse().getCode() + "[" + sec.getTimeString() + "] [credit: " + sec.getCourse().getCredits() + "]");
                }
                System.out.println("\t\t**International student must enroll at least 12 credits.");
            } else {
                for (int j = 0; j < enrolled.size(); j++) {
                    Section sec = enrolled.get(j);
                    System.out.println("\t\t" + sec.getCourse().getCode() + "[" + sec.getTimeString() + "] [credit: " + sec.getCourse().getCredits() + "]");
                }
                double due = student.tuition(creditsEnrolled);
                System.out.println("\t\t**Total credits enrolled: " + creditsEnrolled + " [tuition due: $" + df.format(due) + "]");
            }
        }
        System.out.println("* end of list *");
        return false;
    }

    private boolean printGraduation(StringTokenizer tok) {
        if (schedule.getNumSections() == 0) {
            System.out.println("Schedule is empty!");
            return false;
        }
        List<Student> eligible = new List<>();
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            int enrolled = 0;
            for (int j = 0; j < schedule.getNumSections(); j++) {
                Section sec = schedule.getAt(j);
                if (sec.contains(s)) {
                    enrolled += sec.getCourse().getCredits();
                }
            }
            if (s.getCreditCompleted() + enrolled >= 120) {
                eligible.add(s);
            }
        }
        sortByMajor(eligible);
        System.out.println("* List of students eligible for graduation, ordered by major *");
        for (int i = 0; i < eligible.size(); i++) {
            Student s = eligible.get(i);
            System.out.println(s.getProfile() + "[" + s.getMajor() + "]");
        }
        System.out.println("* end of list *");
        return false;
    }

    private void sortByMajor(List<Student> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < list.size(); j++) {
                int c = list.get(j).getMajor().getCode().compareTo(list.get(minIdx).getMajor().getCode());
                if (c < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Student tmp = list.get(i);
                list.set(i, list.get(minIdx));
                list.set(minIdx, tmp);
            }
        }
    }

    private boolean handleOpenSection(StringTokenizer tok) {
        if (!tok.hasMoreTokens()) {
            return false;
        }
        String cName = tok.nextToken();
        Course course = Course.fromString(cName);
        if (course == null) {
            System.out.println("INVALID: course name " + cName + " does not exist.");
            return false;
        }
        if (!tok.hasMoreTokens()) {
            return false;
        }
        int period = Integer.parseInt(tok.nextToken());
        if (period < 1 || period > 6) {
            System.out.println("INVALID: period " + period + " does not exist.");
            return false;
        }
        if (schedule.getSection(course, period) != null) {
            System.out.println("INVALID: " + course.getCode() + " period " + period + " already exists.");
            return false;
        }
        if (!tok.hasMoreTokens()) {
            return false;
        }
        String profName = tok.nextToken();
        Instructor inst = Instructor.fromString(profName);
        if (inst == null) {
            System.out.println("INVALID: faculty " + profName + " does not exist.");
            return false;
        }
        if (schedule.teacherBusy(inst, period)) {
            System.out.println("INVALID: " + inst + " time conflict.");
            return false;
        }
        if (!tok.hasMoreTokens()) {
            return false;
        }
        String roomName = tok.nextToken();
        Classroom room = Classroom.fromString(roomName);
        if (room == null) {
            System.out.println("INVALID: location " + roomName + " does not exist.");
            return false;
        }
        if (schedule.roomUsed(room, period)) {
            System.out.println("INVALID: " + room.toString() + " not available.");
            return false;
        }
        Section section = new Section(course, period, inst, room);
        schedule.add(section);
        System.out.println("[" + course.getCode() + " " + section.getTimeString() + "] [" + inst + "] " + room.toString() + " added to the schedule.");
        return false;
    }

    private boolean handleCloseSection(StringTokenizer tok) {
        if (!tok.hasMoreTokens()) {
            return false;
        }
        String cName = tok.nextToken();
        Course course = Course.fromString(cName);
        if (course == null) {
            System.out.println("INVALID: course name " + cName + " does not exist.");
            return false;
        }
        if (!tok.hasMoreTokens()) return false;
        int period = Integer.parseInt(tok.nextToken());
        if (period < 1 || period > 6) {
            System.out.println("INVALID: period " + period + " does not exist.");
            return false;
        }
        Section section = schedule.getSection(course, period);
        if (section == null) {
            String[] times = {"8:30", "10:20", "12:10", "14:00", "15:50", "17:40"};
            String timeStr = (period >= 1 && period <= 6) ? times[period - 1] : "?";
            System.out.println(course.getCode() + " " + timeStr + " does not exist.");
            return false;
        }
        if (section.getNumStudents() > 0) {
            System.out.println(course.getCode() + " " + section.getTimeString() + " cannot be removed ["
                + section.getNumStudents() + " student(s) enrolled]");
            return false;
        }
        schedule.remove(section);
        System.out.println(course.getCode() + " " + section.getTimeString() + " removed.");
        return false;
    }

    private boolean handleEnroll(StringTokenizer tok) {
        Profile profile = readProfile(tok);
        if (profile == null) {
            return false;
        }
        Student student = studentList.getStudent(profile);
        if (student == null) {
            System.out.println("INVALID: " + profile + " does not exist.");
            return false;
        }
        if (!tok.hasMoreTokens()) {
            return false;
        }
        String cName = tok.nextToken();
        Course course = Course.fromString(cName);
        if (course == null) {
            System.out.println("INVALID: course name " + cName + " does not exist.");
            return false;
        }
        if (!tok.hasMoreTokens()) {
            return false;
        }
        int period = Integer.parseInt(tok.nextToken());
        if (period < 1 || period > 6) {
            System.out.println("INVALID: period " + period + " does not exist.");
            return false;
        }
        Section section = schedule.getSection(course, period);
        if (section == null) {
            String[] times = {"8:30", "10:20", "12:10", "14:00", "15:50", "17:40"};
            String timeStr = (period >= 1 && period <= 6) ? times[period - 1] : "?";
            System.out.println("INVALID: " + course.getCode() + " " + timeStr + " does not exist.");
            return false;
        }
        if (section.contains(student)) {
            System.out.println(profile + " already enrolled in " + course.getCode());
            return false;
        }
        boolean inCourse = false;
        for (int i = 0; i < schedule.getNumSections(); i++) {
            Section s = schedule.getAt(i);
            if (s.getCourse() == course && s.contains(student)) {
                inCourse = true;
                break;
            }
        }
        if (inCourse) {
            System.out.println(profile + " already enrolled in " + course.getCode());
            return false;
        }
        String standing = student.getStanding();
        String reqStanding = course.getMinStanding();
        int sn = -1;
        if ("Freshman".equals(standing)) {
            sn = 0;
        }
        if ("Sophomore".equals(standing)) {
            sn = 1;
        }
        if ("Junior".equals(standing)) {
            sn = 2;
        }
        if ("Senior".equals(standing)) {
            sn = 3;
        }
        int rn = -1;
        if ("Freshman".equals(reqStanding)) {
            rn = 0;
        }
        if ("Sophomore".equals(reqStanding)) {
            rn = 1;
        }
        if ("Junior".equals(reqStanding)) {
            rn = 2;
        }
        if ("Senior".equals(reqStanding)) {
            rn = 3;
        }
        if (sn < rn) {
            System.out.println("Prereq: " + reqStanding + " - " + profile + " [" + standing + "]");
            return false;
        }
        if (course.getMajorOnly() != null && student.getMajor() != course.getMajorOnly()) {
            System.out.println("Prereq: major only - " + profile + " [" + student.getMajor().getCode() + "]");
            return false;
        }
        boolean conflict = false;
        for (int i = 0; i < schedule.getNumSections(); i++) {
            if (schedule.getAt(i).getPeriod() == period && schedule.getAt(i).contains(student)) {
                conflict = true;
                break;
            }
        }
        if (conflict) {
            System.out.println("Time conflict: " + profile + " enrolled in another class at period " + period);
            return false;
        }
        int sum = 0;
        for (int i = 0; i < schedule.getNumSections(); i++) {
            if (schedule.getAt(i).contains(student)) {
                sum += schedule.getAt(i).getCourse().getCredits();
            }
        }
        if (sum + course.getCredits() > 20) {
            System.out.println("Cannot enroll " + profile + "; now has " + sum + " will exceeds credit limit of 20.");
            return false;
        }
        if (student instanceof International && ((International) student).isStudyAbroad()) {
            if (sum + course.getCredits() > 12) {
                System.out.println("International student study abroad cannot enroll more than 12 credits.");
                return false;
            }
        }
        if (section.isFull()) {
            System.out.println("Cannot enroll " + profile + ", " + course.getCode() + " " + section.getTimeString() + " is full.");
            return false;
        }
        schedule.enroll(section, student);
        System.out.println(profile + " added to " + course.getCode() + " " + section.getTimeString());
        return false;
    }

    private boolean handleDrop(StringTokenizer tok) {
        Profile profile = readProfile(tok);
        if (profile == null) {
            return false;
        }
        Student student = studentList.getStudent(profile);
        if (student == null) {
            System.out.println("INVALID: " + profile + " does not exist.");
            return false;
        }
        if (!tok.hasMoreTokens()) {
            return false;
        }
        Course course = Course.fromString(tok.nextToken());
        if (course == null) {
            return false;
        }
        if (!tok.hasMoreTokens()) {
            return false;
        }
        int period = Integer.parseInt(tok.nextToken());
        if (period < 1 || period > 6) {
            return false;
        }
        Section section = schedule.getSection(course, period);
        if (section == null) {
            String[] times = {"8:30", "10:20", "12:10", "14:00", "15:50", "17:40"};
            String timeStr = (period >= 1 && period <= 6) ? times[period - 1] : "?";
            System.out.println(course.getCode() + " " + timeStr + " does not exist.");
            return false;
        }
        if (!section.contains(student)) {
            System.out.println(profile + " is not enrolled in this section.");
            return false;
        }
        schedule.drop(section, student);
        System.out.println(profile + " dropped from " + course.getCode() + " " + section.getTimeString());
        return false;
    }

    private Date toDate(String s) {
        String[] parts = s.split("/");
        if (parts.length != 3) {
            return null;
        }
        try {
            int m = Integer.parseInt(parts[0].trim());
            int d = Integer.parseInt(parts[1].trim());
            int y = Integer.parseInt(parts[2].trim());
            return new Date(m, d, y);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Profile readProfile(StringTokenizer tok) {
        if (!tok.hasMoreTokens()) {
            return null;
        }
        String fname = tok.nextToken();
        if (!tok.hasMoreTokens()) {
            return null;
        }
        String lname = tok.nextToken();
        if (!tok.hasMoreTokens()) {
            return null;
        }
        String dateStr = tok.nextToken();
        Date dob = toDate(dateStr);
        if (dob == null || !dob.isValid()) {
            return null;
        }
        return new Profile(fname, lname, dob);
    }
}

