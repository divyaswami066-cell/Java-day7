
package BankingSystem;

public class Main {
    public static void main(String[] args) {
        BankAccountDAO dao = new BankAccountDAO();

        BankAccount a1 =
            new SavingsAccount(101, "Divya", 10000.0);

        BankAccount a2 =
            new CurrentAccount(102, "Rahul", 20000.0);

        // Insert accounts
        dao.insertAccount(a1);
        dao.insertAccount(a2);

        // Search and display account
        System.out.println("\nAccount Details:");
        BankAccount account = dao.searchAccount(101);

        if (account != null) {
            account.displayAccount();
        }

        // Deposit
        System.out.println("\nDepositing 2000:");
        dao.deposit(101, 2000.0);

        // Withdraw
        System.out.println("\nWithdrawing 1000:");
        dao.withdraw(101, 1000.0);

        // Display updated account
        System.out.println("\nUpdated Account Details:");
        account = dao.searchAccount(101);

        if (account != null) {
            account.displayAccount();
        }
    }
}
