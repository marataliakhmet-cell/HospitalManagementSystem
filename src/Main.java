import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Aruzhan Bekova", 24, "Bronchitis", 5000);
        patients[1] = new Patient("Daniyar Omarov", 41, "Hypertension", 12500);
        patients[2] = new Patient();
        patients[2].setName("Madina Serik");
        patients[2].setAge(33);
        patients[2].setDiagnosis("Migraine");

        Doctor[] doctors = new Doctor[3];
        doctors[0] = new Doctor("Yerlan Akhmetov", 48, "Cardiologist", 650000);
        doctors[1] = new Doctor("Saule Nurlanova", 39, "Therapist", 480000);
        doctors[2] = new Doctor();
        doctors[2].setName("Timur Kassymov");
        doctors[2].setAge(35);
        doctors[2].setSpecialization("Neurologist");
        doctors[2].setSalary(520000);

        Department[] departments = new Department[2];
        departments[0] = new Department("Cardiology", new Doctor[]{doctors[0]});
        departments[1] = new Department("General Medicine", new Doctor[]{doctors[1], doctors[2]});

        Appointment[] appointments = new Appointment[3];
        appointments[0] = new Appointment(patients[0], doctors[1], "12.01.2027", "09:30", "204");
        appointments[1] = new Appointment(patients[1], doctors[0], "12.01.2027", "11:00", "310");
        appointments[2] = new Appointment(patients[2], doctors[2], "13.01.2027", "14:15", "118");

        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};

        System.out.println("===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println();
        System.out.println("--- All people ---");
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
            System.out.println();
        }

        System.out.println("--- Appointment before specialization change ---");
        appointments[0].displayInfo();
        doctors[1].setSpecialization("Pulmonologist");
        System.out.println("--- Appointment after specialization change ---");
        appointments[0].displayInfo();

        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);
        int choice;

        do {
            printMenu();
            choice = readInt(scanner, "Choose an option: ");
            System.out.println();

            switch (choice) {
                case 1:
                    for (int i = 0; i < patients.length; i++) {
                        System.out.println(patients[i]);
                    }
                    break;
                case 2:
                    for (int i = 0; i < doctors.length; i++) {
                        System.out.println(doctors[i]);
                    }
                    break;
                case 3:
                    for (int i = 0; i < departments.length; i++) {
                        departments[i].displayInfo();
                    }
                    break;
                case 4:
                    for (int i = 0; i < appointments.length; i++) {
                        appointments[i].displayInfo();
                    }
                    break;
                case 5:
                    showPerson(scanner, people);
                    break;
                case 6:
                    chargePatient(scanner, patients);
                    break;
                case 7:
                    payPatientBill(scanner, patients);
                    break;
                case 8:
                    updateSpecialization(scanner, doctors);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Error: there is no such option.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========== MENU ==========");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static int readInt(Scanner scanner, String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Error: enter a whole number: ");
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner, String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            scanner.nextLine();
            System.out.print("Error: enter a number: ");
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    private static Person findPerson(Person[] people, int id) {
        for (int i = 0; i < people.length; i++) {
            if (people[i].hasId(id)) {
                return people[i];
            }
        }
        return null;
    }

    private static Patient findPatient(Patient[] patients, int id) {
        for (int i = 0; i < patients.length; i++) {
            if (patients[i].hasId(id)) {
                return patients[i];
            }
        }
        return null;
    }

    private static Doctor findDoctor(Doctor[] doctors, int id) {
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i].hasId(id)) {
                return doctors[i];
            }
        }
        return null;
    }

    private static void showPerson(Scanner scanner, Person[] people) {
        int id = readInt(scanner, "Enter ID: ");
        Person person = findPerson(people, id);
        if (person == null) {
            System.out.println("Error: person not found.");
            return;
        }
        person.displayInfo();
    }

    private static void chargePatient(Scanner scanner, Patient[] patients) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = findPatient(patients, id);
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter charge amount: ");
        if (patient.addCharge(amount)) {
            System.out.println("Charge added. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: charge rejected. Balance: " + patient.getOutstandingBalance());
        }
    }

    private static void payPatientBill(Scanner scanner, Patient[] patients) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = findPatient(patients, id);
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter payment amount: ");
        if (patient.payBill(amount)) {
            System.out.println("Payment accepted. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: payment rejected. Balance: " + patient.getOutstandingBalance());
        }
    }

    private static void updateSpecialization(Scanner scanner, Doctor[] doctors) {
        int id = readInt(scanner, "Enter doctor ID: ");
        Doctor doctor = findDoctor(doctors, id);
        if (doctor == null) {
            System.out.println("Error: doctor not found.");
            return;
        }
        System.out.print("Enter new specialization: ");
        String specialization = scanner.nextLine();
        if (doctor.setSpecialization(specialization)) {
            System.out.println("Specialization updated: " + doctor.getSpecialization());
        } else {
            System.out.println("Error: specialization cannot be blank.");
        }
    }
}
