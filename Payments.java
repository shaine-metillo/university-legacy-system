public interface Payments {
    double getInitial();
    double calculateTuitionOrStipend();
    void processPayment(double amount);
    void applyScholarshipOrGrant(double percentage);
}
