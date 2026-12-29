# Test results

The menu scenarios were run in `Main` in one session. The input column shows the menu option first, then the entered values. Object creation, validation and infinite amounts were checked with `HospitalTest`, its output is in [test-output.txt](test-output.txt).

| Scenario | Input | Expected result | Actual result | Status |
|---|---|---|---|---|
| Create patient and doctor objects | 2 patients and 2 doctors in `HospitalTest` | Unique IDs across both subclasses | IDs 1, 2, 3, 4 | Pass |
| Invalid values in constructor | Blank name, age 130, salary NaN | Safe defaults | Unknown, 0, 0.0 | Pass |
| Invalid values in setters | Blank name, age 121, salary -1000 | Existing values unchanged | Aruzhan Bekova, 24, 650000.0 | Pass |
| Charge 2000 to balance 5000 | 6, ID 1, 2000 | Balance becomes 7000 | Charge added. New balance: 7000.0 | Pass |
| Pay 3000 from balance 7000 | 7, ID 1, 3000 | Balance becomes 4000 | Payment accepted. New balance: 4000.0 | Pass |
| Pay 5000 from balance 4000 | 7, ID 1, 5000 | Rejected; balance unchanged | Error: payment rejected. Balance: 4000.0 | Pass |
| Zero amount | 6, ID 1, 0 | Rejected; balance unchanged | Error: charge rejected. Balance: 4000.0 | Pass |
| Negative amount | 6, ID 1, -100 | Rejected; balance unchanged | Error: charge rejected. Balance: 4000.0 | Pass |
| Nonfinite amount | 6, ID 1, NaN | Rejected; balance unchanged | Error: charge rejected. Balance: 4000.0 | Pass |
| Infinite amount | `addCharge` and `payBill` with Infinity in `HospitalTest` | Rejected; balance unchanged | Both returned false, balance 4000.0 | Pass |
| Update a doctor specialization | 8, ID 4, Surgeon, then 4 | Appointment displays updated value | Appointment of Daniyar Omarov shows Surgeon | Pass |
| Display departments | 3 | Correct doctors in each department | Cardiology: doctor 4; General Medicine: doctors 5 and 6 | Pass |
| Display appointments | 4 | Patient, doctor, date, time and room | 3 appointments with correct people and details | Pass |
| Unknown ID | 5, ID 99 | Error message; menu continues | Error: person not found. Menu shown again | Pass |
| Text in the menu | abc | Error message; menu continues | Error: enter a whole number | Pass |
| Unknown menu option | 9 | Error message; menu continues | Error: there is no such option. Menu shown again | Pass |
| Select Exit | 0 | Application terminates normally | Goodbye! Exit code 0 | Pass |
