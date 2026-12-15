import java.util.List;
import java.util.Scanner;

public class Enrollment extends UniversityLegacySystem {
    public static List<UniversityEntityOperations> database;
    public static Scanner scanner = new Scanner(System.in);

    public Enrollment(List<UniversityEntityOperations> database, Scanner scanner) {
        Enrollment.database = database;
        Enrollment.scanner = scanner;
    }

    public void enrollInCourse() {
        UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
            System.out.print("Course Code (e.g., IT202): ");
            String courseCode = scanner.nextLine();

            int units = readInteger("Units: ");

            if (units <= 0) {
                System.out.println("[ERROR] Units must be greater than zero.");
                return;
            }

            entity.enrollCourse(courseCode, units);
        }
    }
    
    public void dropCourse() {
        UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
            System.out.print("Course Code to delete (e.g., IT202): ");
            String courseCode = scanner.nextLine().trim();
            
            entity.dropCourse(courseCode);
        }
    }
}
