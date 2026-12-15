import java.util.List;
import java.util.Scanner;


public class SpecialAdmin extends UniversityLegacySystem {
    public static List<UniversityEntityOperations> database;
    public static Scanner scanner = new Scanner(System.in);


    public SpecialAdmin(List<UniversityEntityOperations> database, Scanner scanner) {
        SpecialAdmin.database = database;
        SpecialAdmin.scanner = scanner;
    }


    public void specialAdministrativeUpdate() {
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
}



