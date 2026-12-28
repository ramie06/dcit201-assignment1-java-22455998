/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 1- Encapsulation
 */
public class WalletTest {
    public static void main(String[] args) {
        // 1. Invalid phone number caught
        try {
            new MoMoWallet("Test User", "123", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone number: " + e.getMessage());
        }
        MoMoWallet wallet1 = new MoMoWallet("Margaret Mensah", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Kofi Boateng", "0247654321", "5678");

        //2. Valid and invalid deposits
        System.out.println("Valid deposit: " + wallet1.deposit(1000)); // Should return true
        System.out.println("Invalid deposit: " + wallet1.deposit(-500)); // Should return false
        
        //3. Withdrawals with the wrong pin
        System.out.println("Withdrawal with wrong PIN: " + wallet1.withdraw(100, "0000")); // Should return false

        //4. Successful withdrawal
        System.out.println("Successful withdrawal: " + wallet1.withdraw(200, "1234")); // Should return true

        // 5. Transfer between wallets
        System.out.println("Transfer: " + wallet1.transfer(wallet2, 300, "1234"));

        // 6. Withdrawal larger than balance
        System.out.println("Withdraw > balance: " + wallet1.withdraw(10000, "1234"));

        // 7. Withdrawal that breaks daily limit (Already withdrew 500 today)
        wallet1.deposit(10000); // Ensure enough balance
        System.out.println("Break daily limit: " + wallet1.withdraw(4501, "1234"));

        // 8. PIN change
        System.out.println("Change PIN: " + wallet1.changePin("1234", "9999"));
        System.out.println("Withdraw with new PIN: " + wallet1.withdraw(100, "9999"));

        // 9. Print both wallets at the end
        System.out.println("\n--- Final Wallet States ---");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}