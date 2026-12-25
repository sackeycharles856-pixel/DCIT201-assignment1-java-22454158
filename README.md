# DCIT 201 Assignment 1 - Object-Oriented Programming in Java

- Full name: Charles Sackey
- Student ID: 22454158
- GitHub repository: https://github.com/sackeycharles856-pixel/dcit201-assignment1-java-22454158

## How to run

From the repository root:

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

Repeat for the other folders:

```bash
cd q2-inheritance
javac *.java
java VehicleTest

cd q3-polymorphism
javac *.java
java PayrollTest

cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1 output

```text
Valid deposit: true
Invalid deposit: false
Wrong-PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Larger-than-balance withdrawal: false
Daily-limit withdrawal: false
PIN change: true
Phone validation: caught IllegalArgumentException
Ama Mensah (024****567): GHS 1050.00
Kofi Asare (020****890): GHS 150.00
```

## Question 2 output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina
Fare for 20 km: GHS 316.00
Reg: GT-2222-20 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 468.00
Reg: GR-3000-50 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 310.00
Reg: GR-9000-45 | Capacity: 45 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 465.00
```

## Question 3 output

```text
EMP001 | Ama Mensah | Role: Salaried | Pay: GHS 5000.00
EMP002 | Kofi Asare | Role: Hourly | Pay: GHS 2100.00
EMP003 | Efua Owusu | Role: Commission | Pay: GHS 750.00
EMP004 | Kwame Mensah | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 9050.00
10% bonus for Ama Mensah: GHS 500.00
15.0% bonus for Ama Mensah: GHS 750.00
EMP001 is on a fixed amount.
EMP002 worked 170 hours.
EMP003 sold GHS 5000.00; their commission role has a fixed base plus sales commission.
EMP004 is on a fixed amount.
```

## Question 4 output

```text
SMS | 0241234567 | Final examination results are ... | GHS 0.05
EMAIL | student@ug.edu.gh | Please check your timetable. | GHS 0.00
PUSH | tok_device123 | A new notice has been posted. | GHS 0.00
FAILED: Invalid recipient
SMS | 0241234567 | This SMS message is deliberate... | GHS 0.10
Total cost: GHS 0.15
Scheduled SMS for 0241234567 at 2027-01-10 09:00
Scheduled Email for student@ug.edu.gh at 2027-01-10 09:00
Scheduled SMS for 0241234567 at 2027-01-10 09:00
```

## In your README

### Question 1

`MoMoWallet` has no `setBalance()` or `getPin()` because balance and PIN are sensitive state that must only change through validated methods. Public balance access could allow outside code to add or remove money without checking limits, correctness of a PIN, or maintaining the transaction count. A public PIN would let anyone read or bypass authorization. Encapsulation keeps the class in a valid state.

### Question 2

```text
Vehicle
├── Trotro
├── Taxi
├── IntercityBus
│   └── VipBus
```

Attempting to override `getRegistrationNumber()` in `Taxi` produces a compiler error because `Vehicle.getRegistrationNumber()` is declared `final`. A final method cannot be overridden by any subclass.

For example:

```java
@Override
public String getRegistrationNumber() {
    return "TAXI-" + super.getRegistrationNumber();
}
```

Compiler error:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

### Question 3

Overloaded methods in `Payroll` show compile-time polymorphism (method overloading): the compiler chooses `calculateBonus(Employee)` or `calculateBonus(Employee, double)` from the argument list. Run-time polymorphism occurs when `calculatePay()`, `getRole()`, and `toString()` are invoked through `Employee` references; the Java Virtual Machine dispatches to the implementation of the actual object.

The array is `Employee[]`, but each element's actual class is known when a virtual method runs. Therefore Java calls the overridden `getRole()` and `calculatePay()` for that object, so every subclass prints its own role and pay.

### Question 4

Trying `new Notification(...)` produces a compiler error because `Notification` is declared `abstract` and has abstract methods. It has no implementation, so Java cannot instantiate it directly.

Compiler error:

```text
Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because it can define shared fields and a concrete `send()` implementation while leaving channel-specific behavior abstract. `Schedulable` is an interface because it specifies only a scheduling capability that unrelated notification classes may implement.

## AI tool statement

I used an AI coding assistant to organize and generate the Java source files, test programs, and README based on this assignment. I will read and be able to explain every line of code and verify the outputs in the lab.
