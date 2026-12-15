import java.util.List;
import java.util.Scanner;

public class Enrollment extends UniversityLegacySystem {
    public static List<Database> database;
    public static Scanner scanner = new Scanner(System.in);

    public Enrollment(List<Database> database, Scanner scanner) {
        Enrollment.database = database;
        Enrollment.scanner = scanner;
    }

    public void enrollInCourse() {
        Database entity = selectEntity();

        if (entity != null) {
            if (entity instanceof Student) {
                Student student = (Student) entity;

                System.out.print("Course Code (e.g., IT202): ");
                String courseCode = scanner.nextLine();

                int units = readInteger("Units: ");

                if (units <= 0) {
                    System.out.println("[ERROR] Units must be greater than zero.");
                    return;
                }

                student.enrollCourse(courseCode, units);
            }
        }
    }
    
    public void dropCourse() {
        Database entity = selectEntity();

        if (entity != null) {
            if (entity instanceof Student) {
                Student student = (Student) entity;
                System.out.print("Course Code to delete (e.g., IT202): ");
                String courseCode = scanner.nextLine().trim();
            
                student.dropCourse(courseCode);
            }
        }
    }
}
