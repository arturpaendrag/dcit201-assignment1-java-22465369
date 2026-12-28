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
Question 3: Polymorphism
Question 4: Abstraction

A.I. use statement