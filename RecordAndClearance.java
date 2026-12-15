import java.util.List;
import java.util.Scanner;

public class RecordAndClearance extends UniversityLegacySystem {
    public static List<UniversityEntityOperations> database;
    public static Scanner scanner = new Scanner(System.in);

    public RecordAndClearance(List<UniversityEntityOperations> database, Scanner scanner) {
        RecordAndClearance.database = database;
        RecordAndClearance.scanner = scanner;
    }

    public void viewRecordAndCheckClearance() {
        UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
            entity.issueTranscriptOrRecord();
            entity.approveClearance();
        }
    }

}
