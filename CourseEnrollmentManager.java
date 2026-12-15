import java.util.HashMap;

public class CourseEnrollmentManager {

    private HashMap<String, Course> enrolledCourses = new HashMap<>();

    public boolean enrollCourse(Course course) {
        String courseCode = course.getCourseCode();

        if (enrolledCourses.containsKey(courseCode)) {
            System.out.println("[ERROR] Course " + courseCode + " is already enrolled.");
            return false;
        }

        enrolledCourses.put(courseCode, course);
        System.out.println("[ENROLL] Course " + courseCode + " successfully enrolled.");
        return true;
    }

    public void displayCourses() {
        for (String code : enrolledCourses.keySet()) {
            System.out.println(code);
        }
    }
}
