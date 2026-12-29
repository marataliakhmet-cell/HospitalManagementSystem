public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (isValidName(name)) {
            this.name = name;
        } else {
            this.name = "Not assigned";
        }
        if (doctors != null) {
            this.doctors = doctors.clone();
        } else {
            this.doctors = new Doctor[0];
        }
    }

    public String getName() {
        return name;
    }

    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    private boolean isValidName(String name) {
        return name != null && !name.isBlank();
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            System.out.println("  " + doctor);
        }
    }
}
