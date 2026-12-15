import java.util.ArrayList;
import java.util.Scanner;

public class UniversityLegacySystem {

    public static ArrayList<UniversityEntityOperations> database = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        //database.add(new RegularUndergrad("2026-001", "Maria Santos",
                //"BS Information Technology"));
        //database.add(new GraduateStudent("2026-002", "Juan Dela Cruz",
                //"AI in Distributed Systems"));
        //database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi",
                //"Tokyo Tech", "ACTIVE"));
        //database.add(new TeachingAssistant("2026-004", "Elena Reyes",
                //"CS101 - Intro to Programming"));
        //database.add(new ExternalAuditor("2026-005", "Carlos Mendoza",
                //"Department of Science and Tech"));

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
                        System.out.print("[INFO] No registered records found.");
                        break;
                    }
                    
                    for (int i = 0; i < database.size(); i++) {
                        UniversityEntityOperations entity = database.get(i);

                        System.out.print(i + ": ");
                        entity.displayInfo();
                    }
                    break;

                case "2": // REGISTER NEW PERSON
                    registerNewPerson();
                    break;

                case "3": // ENROLL IN COURSE
                    enrollInCourse();
                    break;
                    
                case "4": //DELETE COURSE
                    dropCourse();
                    break;

                case "5": // ASSESS TUITION/BILLING AND ADD GRANT
                    assessBillingAndApplyGrant();
                    break;

                case "6": // PROCESS PAYMENT
                    processPayment();
                    break;

                case "7": // VIEW OFFICIAL RECORD AND CHECK CLEARANCE
                    viewRecordAndCheckClearance();
                    break;

                case "8": // SPECIAL ADMINISTRATIVE UPDATE
                    specialAdministrativeUpdate();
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

    private static void registerNewPerson() {
        System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
        String type = scanner.nextLine();
        
        String id;
        boolean isDuplicateId;
        
        do {
            System.out.print("Enter ID: ");
            id = scanner.nextLine().trim();
    
            isDuplicateId = false;
            for (UniversityEntityOperations entity : database) {
                if (entity.getId().equalsIgnoreCase(id)) {
                isDuplicateId = true;
                System.out.println("ID already exists. Try again.");
                break;
                }
            }
        } while (isDuplicateId == true);

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();

        switch (type) {
            case "1": {
                System.out.print("Enter Degree Program: ");
                String program = scanner.nextLine();

                RegularUndergrad undergrad = new RegularUndergrad(id, name, program);
                undergrad.registerToSystem();
                database.add(undergrad);
                break;
            }

            case "2": {
                System.out.print("Enter Thesis Topic: ");
                String topic = scanner.nextLine();

                GraduateStudent graduate = new GraduateStudent(id, name, topic);
                graduate.registerToSystem();
                database.add(graduate);
                break;
            }

            case "3": {
                System.out.print("Enter Home University: ");
                String university = scanner.nextLine();
                String visaStatus;
                
                do {
                    System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
                    visaStatus = scanner.nextLine().trim().toUpperCase();
    
                    if (!visaStatus.equals("ACTIVE") && !visaStatus.equals("EXPIRED")) {
                        System.out.println("[ERROR] Invalid status. Please enter ACTIVE or EXPIRED.");
                    }
                } while (!visaStatus.equals("ACTIVE") && !visaStatus.equals("EXPIRED"));

                InternationalExchangeStudent exchange =
                        new InternationalExchangeStudent(id, name, university, visaStatus);

                exchange.registerToSystem();
                database.add(exchange);
                break;
            }

            case "4": {
                System.out.print("Enter Assigned Course to Assist: ");
                String course = scanner.nextLine();

                TeachingAssistant assistant = new TeachingAssistant(id, name, course);
                assistant.registerToSystem();
                database.add(assistant);
                break;
            }

            case "5": {
                System.out.print("Enter External Organization: ");
                String organization = scanner.nextLine();

                ExternalAuditor auditor = new ExternalAuditor(id, name, organization);
                auditor.registerToSystem();
                database.add(auditor);
                break;
            }

            default:
                System.out.println("[ERROR] Unknown type.");
                break;
        }
    }

    private static void enrollInCourse() {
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
    
    private static void dropCourse() {
        UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
            System.out.print("Course Code to delete (e.g., IT202): ");
            String courseCode = scanner.nextLine().trim();
            
            entity.dropCourse(courseCode);
        }
    }
    
    private static void getInitial() {
        UniversityEntityOperations entity = selectEntity();
        
        if (entity != null) {
            entity.getInitial();
        }
    }

    private static void assessBillingAndApplyGrant() {
        UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
            double initialAmount = entity.getInitial();

            System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialAmount);
            
            entity.calculateTuitionOrStipend();
            
            String answer;
            
            do {
                System.out.print("Apply Grant/Discount? (y/n): ");
                answer = scanner.nextLine().trim();
            } while (!answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("n"));

            if (answer.equalsIgnoreCase("y")) {
                if (entity instanceof GraduateStudent) {
                    System.out.print("Enter flat research grant in PHP: ");
                } else {
                    System.out.print("Enter discount rate (e.g., 0.20 for 20%): ");
                }

                double value = readDouble("Value: ");
                
                while (value <= 0) {
                    System.out.println("[ERROR] Value cannot be negative or zero.");
                    value = readDouble("Value: ");
                }
                
                entity.applyScholarshipOrGrant(value);

                double updatedAmount = entity.calculateTuitionOrStipend();
                System.out.println("[ASSESSMENT] Updated Amount: PHP " + updatedAmount);
            }
        }
    }

    private static void processPayment() {
    UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
    
            double amount = readDouble("Enter Payment Amount (PHP): ");
            entity.processPayment(amount);
        }
    }

    private static void viewRecordAndCheckClearance() {
        UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
            entity.issueTranscriptOrRecord();
            entity.approveClearance();
        }
    }

    private static void specialAdministrativeUpdate() {
        UniversityEntityOperations target = selectEntity();

        if (target == null) {
            return;
        }

        System.out.println("1. Update Thesis Topic (Grad Only)");
        System.out.println("2. Update Visa Status (Exchange Only)");
        System.out.println("3. Update Stipend Amount (TA Only)");
        System.out.print("Select update: ");

        String sub = scanner.nextLine();

        if (sub.equals("1")) {
            if (target instanceof GraduateStudent) {
                GraduateStudent graduate = (GraduateStudent) target;

                System.out.print("New Thesis Topic: ");
                graduate.setThesisTopic(scanner.nextLine());
                System.out.println("Updated successfully.");
            } else {
                System.out.println("[ERROR] This record is not a graduate student.");
            }

        } else if (sub.equals("2")) {
            if (target instanceof InternationalExchangeStudent) {
                InternationalExchangeStudent exchange = (InternationalExchangeStudent) target;
                String visaStatus;
                
                System.out.print("New Visa Status: ");
                do {
                    System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
                    visaStatus = scanner.nextLine().trim().toUpperCase();
    
                    if (!visaStatus.equals("ACTIVE") && !visaStatus.equals("EXPIRED")) {
                        System.out.println("[ERROR] Invalid status. Please enter ACTIVE or EXPIRED.");
                    }
                    
                } while (!visaStatus.equals("ACTIVE") && !visaStatus.equals("EXPIRED"));
                
                exchange.setVisaStatus(visaStatus);
                System.out.println("Updated successfully.");
                
            } else {
                System.out.println("[ERROR] This record is not an exchange student.");
            }

        } else if (sub.equals("3")) {
            if (target instanceof TeachingAssistant) {
                TeachingAssistant assistant = (TeachingAssistant) target;
                double stipend = readDouble("New Monthly Stipend: ");
                
                while (stipend < 0) {
                    System.out.println("[ERROR] Monthly Stipend: cannot be negative.");
                    stipend = readDouble("New Monthly Stipend: ");
                }
                
                assistant.setMonthlyStipend(stipend);
                System.out.println("Updated successfully.");
            } else {
                System.out.println("[ERROR] This record is not a teaching assistant.");
            }

        } else {
            System.out.println("[ERROR] Invalid update option.");
        }
    }


    public static UniversityEntityOperations selectEntity() {
        if (database.isEmpty()) {
            System.out.println("[INFO] No registered records found.");
            return null;
        }

        System.out.print("Enter ID Number: ");
        String id = scanner.nextLine();

        UniversityEntityOperations entity = findEntityById(id);

        if (entity == null) {
            System.out.println("[ERROR] No record found for ID " + id + ".");
        }

        return entity;
    }

    private static UniversityEntityOperations findEntityById(String id) {
        for (UniversityEntityOperations entity : database) {
            if (entity.getId().equalsIgnoreCase(id)) {
                return entity;
            }
        }
    
        return null;
    }

    private static int readInteger(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException error) {
                System.out.println("[ERROR] Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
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
