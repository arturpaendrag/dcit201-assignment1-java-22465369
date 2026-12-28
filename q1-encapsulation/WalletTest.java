// Name: Midodzi Emmanuel Mawuli
// Student ID: 22465369
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Boateng", "0559876543", "4321");

        System.out.println("Valid deposit (GHS 6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (GHS -50): " + ama.deposit(-50.0));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100.0, "9999"));
        System.out.println("Successful withdrawal (GHS 500): " + ama.withdraw(500.0, "1234"));
        System.out.println("Transfer Ama -> Kojo (GHS 300): " + ama.transfer(kojo, 300.0, "1234"));
        System.out.println("Transfer to null wallet: " + ama.transfer(null, 50.0, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 50.0, "1234"));
        System.out.println("Withdraw > balance on Kojo (GHS 500): " + kojo.withdraw(500.0, "4321"));
        System.out.println("Withdraw breaking daily limit (GHS 4500): " + ama.withdraw(4500.0, "1234"));
        System.out.println("Change PIN (wrong old): " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        System.out.println("\nFinal Wallets:");
        System.out.println(ama + " | Transactions: " + ama.getTransactionCount());
        System.out.println(kojo + " | Transactions: " + kojo.getTransactionCount());
    }
}
