import java.util.List;
import java.util.Scanner;

public class Registration {
    public static List<UniversityEntityOperations> database;
    public static Scanner scanner = new Scanner(System.in);

    public Registration(List<UniversityEntityOperations> database, Scanner scanner) {
        Registration.database = database;
        Registration.scanner = scanner;
    }

    public void registerNewPerson() {
        String type;

        while (true) {
            System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
            type = scanner.nextLine().trim();
            if (type.equals("1") || type.equals("2") || type.equals("3") || type.equals("4") || type.equals("5")) {
                break;
            }
            System.out.println("[ERROR] Enter a valid student type.");
        }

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
}
