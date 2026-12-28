# dcit201-assignment1-java-22465369
DCIT 201 Assignment

Name: Midodzi Emmanuel Mawuli
Student I.D.: 22465369
Link to the public repository:

Question 1: Encapsulation

How to run:
1. Open a terminal by clicking on the Terminal tab in VS code.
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
1. Open a terminal by clicking on the Terminal tab in VS code.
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
Question 4: Abstraction

A.I. use statement