public class TeachingAssistant extends Student {
    private String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }
    
    public void setMonthlyStipend(double monthlyStipend) {
        this.monthlyStipend = monthlyStipend;
        calculateTuitionOrStipend();
    }

    @Override
    public void displayInfo() {
        System.out.println("[TA] " + id + " - " + fullName + " (Assisting: " + assignedCourse + ")");
    }
    
    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + fullName + " assigned to assist " + assignedCourse);
    }
    
    @Override
	public void enrollCourse(String courseCode, int units) {
	    super.enrollCourse(courseCode, units);
		System.out.println("[ENROLL] TA " + fullName + " enrolled in " + courseCode);
	}
    
    @Override
	public void dropCourse(String courseCode) {
	    super.dropCourse(courseCode);
		System.out.println("[DROP] TA dropped " + courseCode);
		return;
	}
    
    @Override
    public double getInitial() {
        double initialTuition = (totalUnits * 2800.0) + 6000.0;
        return initialTuition;
    }

    @Override
    public double calculateTuitionOrStipend() {
		if (totalUnits <= 0) {
			System.out.println("[ERROR] No units to pay for.");
			return 0.0;
		}
		
        balance = getInitial() - monthlyStipend - total;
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
            System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + balance);
        }
    }


    @Override
    public void applyScholarshipOrGrant(double percentage) {
        double increaseStipend = 0.0;
        increaseStipend += (monthlyStipend * percentage);
        monthlyStipend += increaseStipend;
        balance -= increaseStipend;
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }


    @Override
    public void issueTranscriptOrRecord() {
        calculateTuitionOrStipend();
        System.out.println("=== TA RECORD: " + fullName + " (Assisting: " + assignedCourse + ") ===");
        double netLedger;
        if (balance < 0) {
            System.out.println("Enrolled: " + courses + " | Net Ledger: PHP " + balance * -1);
        }
        else {
            System.out.println("Enrolled: " + courses + " | Net Ledger: PHP " + balance);
        }
    }


    @Override
    public void approveClearance() {
        if (balance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] TA " + fullName + " cleared.");
        } else {
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + balance);
        }
    }
}

