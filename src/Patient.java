public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        if (isValidDiagnosis(diagnosis)) {
            this.diagnosis = diagnosis;
        } else {
            this.diagnosis = "Not assigned";
        }
        if (isValidBalance(outstandingBalance)) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidDiagnosis(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis;
        return true;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount) || !Double.isFinite(outstandingBalance + amount)) {
            return false;
        }
        outstandingBalance += amount;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance -= amount;
        return true;
    }

    private boolean isValidDiagnosis(String diagnosis) {
        return diagnosis != null && !diagnosis.isBlank();
    }

    private boolean isValidBalance(double balance) {
        return Double.isFinite(balance) && balance >= 0;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Outstanding balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance;
    }
}
