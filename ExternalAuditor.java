public class ExternalAuditor extends Student {
    public String organization;
    private double auditorStipend = 0.0;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
    }

    @Override
    public void displayInfo() {
        System.out.println("[AUDITOR] " + id + " - " + fullName + " (" + organization + ")");
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + fullName + " from " + organization);
    }
    
    @Override
	public void enrollCourse(String courseCode, int units) {
	    super.enrollCourse(courseCode, units);
	    
		if (totalUnits + units > max) {
			System.out.println("[ERROR] Max unit load (" + max + ") exceeded for " + fullName);
			return;
		}
		System.out.println("[ENROLL] Added " + courseCode + " to " + fullName);
	}
    
    @Override
	public void dropCourse(String courseCode) {
	    super.dropCourse(courseCode);
		System.out.println("[AUDIT] Removed " + courseCode);
		return;
	}
    
    @Override
    public double getInitial() {
        double initialTuition = courses.size() * 2000.0;
        return initialTuition;
    }

    @Override
    public double calculateTuitionOrStipend() {
		if (totalUnits <= 0) {
			System.out.println("[ERROR] No units to pay for.");
			return 0.0;
		}
		
        balance = getInitial() - auditorStipend - total;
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
        balance -= total;
        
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
            System.out.println("[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + balance);
        }
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage < 0 || percentage > 1) {
            System.out.println("[ERROR] Discount must be between 0 and 1.");
            return;
        }
        auditorStipend = balance * percentage;
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + fullName + " ===");
        System.out.println("Audited Courses: " + courses);
    }

    @Override
    public void approveClearance() {
        cleared = balance <= 0;
        System.out.println("[CLEARANCE] Library/Campus pass " + (cleared ? "ACTIVE" : "SUSPENDED"));
    }
}
