import java.util.List;
import java.util.Scanner;

public class RecordAndClearance extends UniversityLegacySystem {
    public static List<Database> database;
    public static Scanner scanner = new Scanner(System.in);

    public RecordAndClearance(List<Database> database, Scanner scanner) {
        RecordAndClearance.database = database;
        RecordAndClearance.scanner = scanner;
    }

    public void viewRecordAndCheckClearance() {
        Database entity = selectEntity();

        if (entity != null) {
            if (entity instanceof Student) {
                Student student = (Student) entity;
                student.issueTranscriptOrRecord();
                student.approveClearance();
            }
        }
    }

}
