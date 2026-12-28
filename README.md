# dcit201-assignment1-java-22465369
DCIT 201 Assignment

Name: Midodzi Emmanuel Mawuli
Student I.D.: 22465369
Link to the public repository:

Question 1: Encapsulation

How to run:
1. Open the terminal by right-clicking on the q1-encapsulation folder and selecting Integrated Terminal.
2. Select GitBash from the dropdown in the top right corner of the terminal.
3. In bash terminal, change the directory to match the exact file pathway of the q1-encapsulation folder.
4. Then type in "javac *.java". If no response or errors then move on to the next step.
5. Type in "java WalletTest" and press enter.

Output:
Valid deposit (GHS 6000): true
Invalid deposit (GHS -50): false
Withdraw with wrong PIN: false
Successful withdrawal (GHS 500): true
Transfer Ama -> Kojo (GHS 300): true
Transfer to null wallet: false
Transfer to self: false
Withdraw > balance on Kojo (GHS 500): false
Withdraw breaking daily limit (GHS 4500): false
Change PIN (wrong old): false
Change PIN (valid): true
Caught invalid phone: Phone number must be 10 digits starting with 0.

Final Wallets:
Ama Mensah (024****567): GHS 5200.00 | Transactions: 3
Kojo Boateng (055****543): GHS 300.00 | Transactions: 1

Why there is no setBalance() and no getPin():
If there were a setBalance(), it would let external code
bypass deposit, withdrawal, and daily-limit validation rules, for example, setting a negative balance or crediting free money. Exposing getPin() would break security by leaking the user's secret PIN to any class holding a reference to the Wallet.

What could go wrongif balance were public:
Any external code could directly write wallet.balance = 999999; or wallet.balance = -500; , completely bypassing PIN checks , DAILY_LIMIT, positive-amount checks, and transactionCount tracking.




Question 2: Inheritance

How to run:
1. Open the terminal by right-clicking on the q2-inheritance folder and selecting Integrated Terminal.
2. Select GitBash from the dropdown in the top right corner of the terminal.
3. In bash terminal, change the directory to match the exact file pathway of the q2-inheritance folder.
4. Then type in "javac *.java". If no response or errors then move on to the next step.
5. Type in "java VehicleTest" and press enter.

Output:
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle | 20 km Fare: GHS 21.00
Reg: GW-5678-24 | Capacity: 4 | A/C: Yes | 20 km Fare: GHS 48.00
Reg: AS-9012-23 | Capacity: 45 | Company: STC | 20 km Fare: GHS 55.00
Reg: GT-3456-25 | Capacity: 32 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km Fare: GHS 90.00

Text diagaram of class hierarchy:

Vehicle
+-----Trotro
+-----Taxi
+-----IntercityBus
       +-----VipBus

Overriding getRegistrationNumber() in Taxi:
Compiler error:
Taxi.java:25: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

Explanation of this error:
getRegistrationNumber() is declared final in Vehicle, which prevents any subclass from changing its implementation. This guarantees that a vehicle's registration identifier always behaves consistently across the entire hierarchy.



Question 3: Polymorphism

How to run:
1. Open the terminal by right-clicking on the q3-polymorphism folder and selecting Integrated Terminal.
2. Select GitBash from the dropdown in the top right corner of the terminal.
3. In bash terminal, change the directory to match the exact file pathway of the q3-polymorphism folder.
4. Then type in "javac *.java". If no response or errors then move on to the next step.
5. Type in "java PayrollTest" and press enter.

Output:
--- Staff List ---
EMP-01 | Efua Owusu | Salaried | GHS 4500.00
EMP-02 | Yaw Mensah | Hourly | GHS 4375.00
EMP-03 | Abena Asante | Commission | GHS 3500.00
INT-01 | Kofi Darko | Intern | GHS 1200.00

Total Payroll: GHS 13575.00
Default Bonus (10%) for Efua Owusu: GHS 450.00
Custom Bonus (15%) for Efua Owusu: GHS 675.00

--- Descriptions ---
Efua Owusu is on a fixed amount.
Yaw Mensah worked 170.0 hours.
Abena Asante made GHS 15000.00 in sales.
Kofi Darko is on a fixed amount.

Compile-time polymorphism:
The two calculateBonus methods in Payroll (calculateBonus(Employee e) and calculateBonus(Employee e, double percent)).

Run-time polymorphism:
Calling e.calculatePay() and e.getRole() on Employee references inside Payroll.totalPayroll() and Employee.toString().

Why each employee prints out the correct role:
Even though the array's reference type is Employee[], Java uses dynamic method dispatch at run time to invoke the overridden getRole() and calculatePay() methods belonging to each object's actual subclass type (HourlyEmployee, CommissionEmployee, Intern, or Employee).



Question 4: Abstraction

How to run:
1. Open the terminal by right-clicking on the q4-abstraction folder and selecting Integrated Terminal.
2. Select GitBash from the dropdown in the top right corner of the terminal.
3. In bash terminal, change the directory to match the exact file pathway of the q4-abstraction folder.
4. Then type in "javac *.java". If no response or errors then move on to the next step.
5. Type in "java NotificationTest" and press enter.

Output:
--- Sending All ---
[SMS] Sent to 0241234567 | "Class starts at 8:00 AM tomorr..." | Cost: GHS 0.05
[SMS] Sent to 0509876543 | "Reminder: Your Object-Oriented..." | Cost: GHS 0.10
[Email] Sent to student@htu.edu.gh | "Exam timetable has been releas..." | Cost: GHS 0.00
[Push] Sent to tok_abc123456 | "New lecture slides uploaded!" | Cost: GHS 0.00
[Email] FAILED: Invalid recipient 'invalid-email'.
Total Cost: GHS 0.15

--- Scheduling Valid Schedulable Notifications ---
[SMS] Scheduled for 2026-12-30 09:00 -> 0241234567
[SMS] Scheduled for 2026-12-30 09:00 -> 0509876543
[Email] Scheduled for 2026-12-30 09:00 -> student@htu.edu.gh

Compiler error from trying new Notification(...) in main:
NotificationTest.java:7: error: Notification is abstract; cannot be instantiated
        new Notification("x", "y");
        ^
1 error

Explanation of compiler error:
Notification is an abstract class because it defines incomplete behavior (getChannel(), isValidRecipient(), getCost()). You can only instantiate concrete subclasses that implement those methods.

Why Notification is an abstract class while Schedulable is an interface:
Notification represents an "is-a" base concept that shares state (recipient, message) and common logic (send()) across all notification channels. Schedulable represents a capability ("can-do") that only some notifications support (SmsNotification and EmailNotification, but not PushNotification), and it could also be implemented by unrelated classes outside the Notification hierarchy.



A.I. use statement