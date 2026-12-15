public class GraduateStudent extends Student {
    private String thesisTopic;
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = thesisTopic;
        this.max = 12;
    }

    public void setThesisTopic(String thesisTopic) {
        this.thesisTopic = thesisTopic;
    }
    
    public String getTopic() {
        return thesisTopic;
    }

    @Override
    public void displayInfo() {
        System.out.println("[GRAD] " + id + " - " + fullName + " (Thesis: " + thesisTopic + ")");
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + fullName + " (" + id + ") | Thesis: " + thesisTopic);
    }
    
    @Override
	public void enrollCourse(String courseCode, int units) {
	    super.enrollCourse(courseCode, units);
		System.out.println("[ENROLL] Added grad course " + courseCode + " to " + fullName);
	}
    
    @Override
	public void dropCourse(String courseCode) {
	    super.dropCourse(courseCode);
		System.out.println("[DROP] Dropped grad course " + courseCode);
		return;
	}
    
    @Override
    public double getInitial() {
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double initialTuition = (totalUnits * ratePerUnit) + labAndLibraryFee;
        return initialTuition;
    }

    @Override
    public double calculateTuitionOrStipend() {
		if (totalUnits <= 0) {
			System.out.println("[ERROR] No units to pay for.");
			return 0.0;
		}
		
        balance = getInitial() - researchGrant - total;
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
    public void applyScholarshipOrGrant(double flatAmount) {
        if (flatAmount < 0) {
            System.out.println("[ERROR] Grant cannot be negative.");
            return;
        }
        researchGrant += flatAmount;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + fullName);
    }

    @Override
    public void issueTranscriptOrRecord() {
        calculateTuitionOrStipend();
        System.out.println("=== GRADUATE RECORD: " + fullName + " [" + id + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + totalUnits);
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
                ? "[CLEARANCE] Grad student " + fullName + " is CLEARED."
                : "[CLEARANCE] HOLD: Balance remaining PHP " + balance);
    }
}
