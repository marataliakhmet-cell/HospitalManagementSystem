# Hospital Management System

Console application in Java for a small hospital. It stores patients, doctors, departments and appointments, and lets the user work with them through a menu.

## Classes

| Class | Purpose |
|---|---|
| `Person` | Superclass with id, name and age |
| `Patient` | Extends `Person`, implements `Billable`; diagnosis and outstanding balance |
| `Doctor` | Extends `Person`; specialization and salary |
| `Billable` | Interface with `addCharge` and `payBill` |
| `Department` | Department name and an array of doctors |
| `Appointment` | Links a patient with a doctor |
| `AppointmentDetails` | Date, time and room of an appointment |
| `Main` | Creates the objects and runs the menu |
| `HospitalTest` | Checks validation, IDs and balance operations |

## Object relationships

- **Inheritance:** `Person` is the direct superclass of `Patient` and `Doctor`. `Object` is their indirect superclass, and its `toString()` method is overridden in all three classes.
- **Interface realization:** `Patient` implements `Billable`.
- **Aggregation:** `Department` stores doctors that were created outside of it.
- **Association:** `Appointment` stores references to an existing patient and doctor.
- **Composition:** `Appointment` creates its own `AppointmentDetails` object.

UML diagram: [docs/uml-class-diagram.png](docs/uml-class-diagram.png)

## How to run

IntelliJ IDEA: open the project folder, set a JDK (11 or newer) and run `src/Main.java`.

Terminal, from the project root:

```
javac -d out src/*.java
java -cp out Main
```

Run the tests:

```
java -cp out HospitalTest
```

## Menu

```
1 - Display all patients
2 - Display all doctors
3 - Display departments and their doctors
4 - Display appointments and their details
5 - Find a person by ID
6 - Add a patient charge
7 - Pay a patient bill
8 - Update a doctor's specialization
0 - Exit
```

## Testing

Test scenarios with expected and actual results are in [docs/TESTS.md](docs/TESTS.md).
