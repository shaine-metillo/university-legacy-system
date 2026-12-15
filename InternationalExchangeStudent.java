public class InternationalExchangeStudent extends Student {
    private String homeUniversity;
    private String visaStatus;
    private double foreignStipend = 0.0;

    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        this.homeUniversity = homeUniversity;
        this.visaStatus = visaStatus;
        this.max = 18;
    }

    public void setVisaStatus(String visaStatus) {
        this.visaStatus = visaStatus;
    }

    @Override
    public void displayInfo() {
        System.out.println("[EXCHANGE] " + id + " - " + fullName + " (" + homeUniversity + ")");
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + fullName + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }
    
    @Override
	public void enrollCourse(String courseCode, int units) {
	    
	    if (!visaStatus.equalsIgnoreCase("ACTIVE")) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return;
        }
        
	    super.enrollCourse(courseCode, units);
		System.out.println("[ENROLL] Exchange student enrolled in " + courseCode);
	}
    
    @Override
	public void dropCourse(String courseCode) {
	    super.dropCourse(courseCode);
		System.out.println("[DROP] Removed " + courseCode + " from exchange record.");
		return;
	}
    
    @Override
    public double getInitial() {
        double ratePerUnit = 1500.0;
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;
        double initialTuition = (totalUnits * ratePerUnit) + adminFee + foreignStudentSurcharge;
        return initialTuition;
    }

    @Override
    public double calculateTuitionOrStipend() {
		if (totalUnits <= 0) {
			System.out.println("[ERROR] No units to pay for.");
			return 0.0;
		}
		
        balance = getInitial() - foreignStipend - total;
        if (balance <= 0) {
            System.out.println("Fully Paid");
            if(balance < 0) {
                System.out.println("[CREDIT] Credit Balance: " + balance * -1);
            }
            else {
                System.out.println("[CREDIT] Credit Balance: " + balance);
            }
            
            return balance;
        }
        else {
            System.out.println("[PAYABLES] Total Payables: " + balance);
            return balance;
        }
    }

    @Override
    public void processPayment(double amount) {
		if (totalUnits <= 0) {
			System.out.println("[ERROR] No units to pay for.");
			return;
		}
		
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        
        calculateTuitionOrStipend();
        
        total += amount;
        balance -= amount;
        
        if (balance <= 0) {
            System.out.println("Fully Paid");
            if(balance < 0) {
                System.out.println("[CREDIT] Available Credit: PHP " + balance * -1);
            }
            else {
                System.out.println("[CREDIT] Available Credit: PHP " + balance);
            }
        }
        else {
            System.out.println("[BILLING] Foreign wire/cash payment of PHP " + amount + ". Remaining: PHP " + balance);
        }
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage < 0 || percentage > 1) {
            System.out.println("[ERROR] Discount must be between 0 and 1.");
            return;
        }
        foreignStipend = 7500.0 * percentage;
        System.out.println("[GRANT] Applied partner MOU discount to surcharge.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        calculateTuitionOrStipend();
        System.out.println("=== EXCHANGE RECORD: " + fullName + " (" + homeUniversity + ") ===");
        if (balance < 0) {
            System.out.println("Visa: " + visaStatus + " | Courses: " + courses + " | Due: PHP " + balance * -1);
        }
        else {
             System.out.println("Visa: " + visaStatus + " | Courses: " + courses + " | Due: PHP " + balance);
        }
    }

    @Override
    public void approveClearance() {
        cleared = balance <= 0 && visaStatus.equalsIgnoreCase("ACTIVE");
        System.out.println(cleared
                ? "[CLEARANCE] Exchange student cleared for departure/exams."
                : "[CLEARANCE] HOLD: Check balance or visa status.");
    }
}
