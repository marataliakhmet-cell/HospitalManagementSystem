public class HospitalTest {
    public static void main(String[] args) {
        Patient patient = new Patient("Aruzhan Bekova", 24, "Bronchitis", 5000);
        Doctor doctor = new Doctor("Yerlan Akhmetov", 48, "Cardiologist", 650000);
        Patient emptyPatient = new Patient();
        Doctor emptyDoctor = new Doctor();
        check("IDs of 4 objects", "1 2 3 4", patient.getId() + " " + doctor.getId() + " "
                + emptyPatient.getId() + " " + emptyDoctor.getId());

        Patient wrongPatient = new Patient("  ", 130, "", -50);
        check("Constructor: blank name", "Unknown", wrongPatient.getName());
        check("Constructor: age 130", 0, wrongPatient.getAge());
        check("Constructor: blank diagnosis", "Not assigned", wrongPatient.getDiagnosis());
        check("Constructor: balance -50", 0.0, wrongPatient.getOutstandingBalance());

        Doctor wrongDoctor = new Doctor(null, -1, null, Double.NaN);
        check("Constructor: null name", "Unknown", wrongDoctor.getName());
        check("Constructor: null specialization", "Not assigned", wrongDoctor.getSpecialization());
        check("Constructor: salary NaN", 0.0, wrongDoctor.getSalary());

        patient.setName("");
        patient.setAge(121);
        doctor.setSalary(-1000);
        check("Setter: blank name", "Aruzhan Bekova", patient.getName());
        check("Setter: age 121", 24, patient.getAge());
        check("Setter: salary -1000", 650000.0, doctor.getSalary());

        check("Charge 2000 accepted", true, patient.addCharge(2000));
        check("Balance after charge", 7000.0, patient.getOutstandingBalance());
        check("Pay 3000 accepted", true, patient.payBill(3000));
        check("Balance after payment", 4000.0, patient.getOutstandingBalance());
        check("Pay 5000 accepted", false, patient.payBill(5000));

        double[] wrongAmounts = {0, -100, Double.NaN, Double.POSITIVE_INFINITY};
        for (double amount : wrongAmounts) {
            check("Charge " + amount + " accepted", false, patient.addCharge(amount));
            check("Pay " + amount + " accepted", false, patient.payBill(amount));
        }
        check("Balance unchanged", 4000.0, patient.getOutstandingBalance());

        Patient bigBalance = new Patient("Test", 30, "Test", Double.MAX_VALUE);
        check("Charge with overflow accepted", false, bigBalance.addCharge(Double.MAX_VALUE));

        Appointment appointment = new Appointment(patient, doctor, "12.01.2027", "09:30", "204");
        doctor.setSpecialization("Surgeon");
        check("Specialization in appointment", "Surgeon", appointment.getDoctor().getSpecialization());
    }

    private static void check(String name, Object expected, Object actual) {
        String result = "FAIL";
        if (expected.equals(actual)) {
            result = "PASS";
        }
        System.out.println(result + " | " + name + " | expected: " + expected + " | actual: " + actual);
    }
}
