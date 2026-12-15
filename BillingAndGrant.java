import java.util.List;
import java.util.Scanner;

public class BillingAndGrant extends UniversityLegacySystem {
    public static List<UniversityEntityOperations> database;
    public static Scanner scanner = new Scanner(System.in);

    public BillingAndGrant(List<UniversityEntityOperations> database, Scanner scanner) {
        BillingAndGrant.database = database;
        BillingAndGrant.scanner = scanner;
    }

    public void getInitial() {
        UniversityEntityOperations entity = selectEntity();
        
        if (entity != null) {
            entity.getInitial();
        }
    }
        
    public void assessBillingAndApplyGrant() {
        UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
            if(entity.getUnits() <= 0) {
                System.out.println("[ERROR] No units to bill or apply grant/discount to.");
			    return;
            }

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
                if(updatedAmount < 0) {
                    System.out.println("[ASSESSMENT] Updated Amount: PHP " + updatedAmount * -1);
                }
                else {
                    System.out.println("[ASSESSMENT] Updated Amount: PHP " + updatedAmount);
                }
            }
        }
    }

    public void processPayment() {
    UniversityEntityOperations entity = selectEntity();

        if (entity != null) {
    
            double amount = readDouble("Enter Payment Amount (PHP): ");
            entity.processPayment(amount);
        }
    }

}
