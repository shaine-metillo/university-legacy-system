import java.util.ArrayList;
import java.util.Scanner;

public class UniversityLegacySystem {

    public static ArrayList<Database> database = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Registration registration = new Registration(database, scanner);
        Enrollment enrollment = new Enrollment(database, scanner);
        BillingAndGrant billgrant = new BillingAndGrant(database, scanner);
        RecordAndClearance recordclear = new RecordAndClearance(database, scanner);
        SpecialAdmin admin = new SpecialAdmin(database, scanner);

        //database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
        //database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
        //database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
        //database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
        //database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));

        boolean running = true;

        while (running) {
            System.out.println("\n=======================================================");
            System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (LEGACY v1)");
            System.out.println("=======================================================");
            System.out.println("1. List All Registered Records");
            System.out.println("2. Register New Person");
            System.out.println("3. Enroll Course");
            System.out.println("4. Drop Course");
            System.out.println("5. Assess Tuition / Billing & Apply Grant");
            System.out.println("6. Process Payment");
            System.out.println("7. View Official Record & Check Clearance");
            System.out.println("8. Special Administrative Update");
            System.out.println("0. Exit System");
            System.out.print("Select option: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1": // LIST ALL REGISTERED RECORDS
                    if(database.size() <= 0) {
                        System.out.println("[INFO] No registered records found.");
                        break;
                    }

                    for (int i = 0; i < database.size(); i++) {
                        Database entity = database.get(i);

                        System.out.print(i + ": ");
                        entity.displayInfo();
                    }

                    break;

                case "2": // REGISTER NEW PERSON
                    registration.registerNewPerson();
                    break;

                case "3": // ENROLL IN COURSE
                    enrollment.enrollInCourse();
                    break;
                    
                case "4": //DELETE COURSE
                    enrollment.dropCourse();
                    break;

                case "5": // ASSESS TUITION/BILLING AND ADD GRANT
                    billgrant.assessBillingAndApplyGrant();
                    break;

                case "6": // PROCESS PAYMENT
                    billgrant.processPayment();
                    break;

                case "7": // VIEW OFFICIAL RECORD AND CHECK CLEARANCE
                    recordclear.viewRecordAndCheckClearance();
                    break;

                case "8": // SPECIAL ADMINISTRATIVE UPDATE
                    admin.specialAdministrativeUpdate();
                    break;

                case "0": // EXIT
                    running = false;
                    System.out.println("Shutting down University Legacy System...");
                    break;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }

        scanner.close();
    }

    public static Database selectEntity() {
        if (database.isEmpty()) {
            System.out.println("[INFO] No registered records found.");
            return null;
        }

        System.out.print("Enter ID Number: ");
        String id = scanner.nextLine();

        Database entity = findEntityById(id);

        if (entity == null) {
            System.out.println("[ERROR] No record found for ID " + id + ".");
        }

        return entity;
    }

    private static Database findEntityById(String id) {
        for (Database entity : database) {
            if (entity.getId().equalsIgnoreCase(id)) {
                return entity;
            }
        }
    
        return null;
    }

    public static int readInteger(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException error) {
                System.out.println("[ERROR] Please enter a valid whole number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException error) {
                System.out.println("[ERROR] Please enter a valid number.");
            }
        }
    }
}
