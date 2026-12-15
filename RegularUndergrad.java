public class RegularUndergrad extends Student {
    private String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = program;
    }

    @Override
    public void displayInfo() {
        System.out.println("[UNDERGRAD] " + id + " - " + fullName + " (" + program + ")");
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + fullName + " (" + id + ") registered under " + program);
    }
    
    @Override
    public double getInitial() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double initialTuition = (totalUnits * ratePerUnit) + miscFee;
        return initialTuition;
    }
    
    @Override
	public void enrollCourse(String courseCode, int units) {
	    super.enrollCourse(courseCode, units);
		System.out.println("[ENROLL] Added " + courseCode + " to " + fullName);
	}
    
    @Override
	public void dropCourse(String courseCode) {
	    super.dropCourse(courseCode);
		System.out.println("[DROP] Removed " + courseCode + " from " + fullName);
		return;
	}

    @Override
    public double calculateTuitionOrStipend() {
		if (totalUnits <= 0) {
			System.out.println("[ERROR] No units to pay for.");
			return 0.0;
		}
		
        balance = getInitial() - (getInitial() * discountRate) - total;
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
        super.processPayment(amount);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage < 0 || percentage > 1) {
            System.out.println("[ERROR] Discount must be between 0 and 1.");
            return;
        }
        discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + fullName);
    }

    @Override
    public void issueTranscriptOrRecord() {
        calculateTuitionOrStipend();
        System.out.println("=== OFFICIAL RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Program: " + program + " | Units: " + totalUnits);
        System.out.println("Courses: " + courses);
        if (balance < 0) {
            System.out.println("Current Balance: PHP " + balance * -1);
        }
        else {
             System.out.println("Current Balance: PHP " + balance);
        }
    }

    @Override
    public void approveClearance() {
        cleared = balance <= 0;
        System.out.println(cleared
                ? "[CLEARANCE] " + fullName + " is CLEARED for exams."
                : "[CLEARANCE] HOLD: " + fullName + " still owes PHP " + balance);
    }
}
