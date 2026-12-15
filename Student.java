import java.util.ArrayList;

public class Student implements Database, EnrollDrop, Payments, Record {
	protected String id;
	protected String fullName;
	protected ArrayList<Course> courses = new ArrayList<>();
	protected int totalUnits = 0;
	protected int max = 24;
	protected double balance = 0.0;
	protected boolean cleared = false;
	protected double initialTuition = 0.0;
	protected double total = 0.0;
	protected CourseEnrollmentManager enrollmentManager = new CourseEnrollmentManager();

	public Student(String id, String fullName) {
		this.id = id;
		this.fullName = fullName;
	}

	public String getId() {
		return id;
	}

	public int getUnits() {
		return totalUnits;
	}

	@Override
	public double getInitial() {
		return initialTuition;
	}

	@Override
	public void registerToSystem() {
		System.out.println("[REG] " + fullName + " (" + id + ") registered.");
	}

	@Override
	public void enrollCourse(String courseCode, int units) {
		if (courseCode == null || courseCode.trim().isEmpty()) {
			System.out.println("[ERROR] Course code cannot be empty.");
			return;
		}

		if (units <= 0) {
			System.out.println("[ERROR] Units must be greater than zero.");
			return;
		}

		for (Course enrolled : courses) {
			if (enrolled.getCourseCode().equalsIgnoreCase(courseCode.trim())) {
				System.out.println("[ERROR] " + courseCode + " is already enrolled by " + fullName);
				return;
			}
		}

		if (totalUnits + units > max) {
			System.out.println("[ERROR] Max unit load (" + max + ") exceeded for " + fullName);
			return;
		}

		Course course = new Course(courseCode.trim(), units);
		courses.add(course);
		totalUnits += units;
		calculateTuitionOrStipend();
	}

	@Override
	public void dropCourse(String courseCode) {
		for (int i = 0; i < courses.size(); i++) {
			Course temp = courses.get(i);
			if (temp.courseCode.equalsIgnoreCase(courseCode)) {
				courses.remove(i);
				totalUnits -= temp.units;
				calculateTuitionOrStipend();
				System.out.println("[DROP] Removed " + courseCode + " from " + fullName);
				return;
			}
		}
		System.out.println("[WARN] Course not found.");
		return;
	}

	@Override
	public double calculateTuitionOrStipend() {
		if (totalUnits <= 0) {
			System.out.println("[ERROR] No units to pay for.");
			return 0.0;
		}
		return balance;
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
			System.out.println("[BILLING] Payment received. Remaining balance: PHP " + balance);
		}
	}

	@Override
	public void applyScholarshipOrGrant(double percentage) {
		System.out.println("[INFO] No scholarship rule is configured for this student type.");
	}

	@Override
	public void issueTranscriptOrRecord() {
		calculateTuitionOrStipend();
		System.out.println("=== STUDENT RECORD: " + fullName + " [" + id + "] ===");
		System.out.println("Units: " + totalUnits);
		System.out.println("Courses: " + courses);
		if(balance <= 0) {
			System.out.println("Credit Balance: PHP " + balance * -1);
		}
		else {
			System.out.println("Current Balance: PHP " + balance);
		}
	}

	@Override
	public void approveClearance() {
		cleared = balance <= 0;
		System.out.println("[CLEARANCE] " + fullName + (cleared ? " is CLEARED." : " has an outstanding balance."));
	}

	@Override
	public void displayInfo() {
		System.out.println(id + " - " + fullName);
	}
}
