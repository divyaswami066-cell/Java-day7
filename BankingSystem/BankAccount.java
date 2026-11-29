package BankingSystem;

public class BankAccount {

    private int accountId;
    private String customerName;
    private double balance;

    public BankAccount(int accountId, String customerName,
                       double balance) {
        this.accountId = accountId;
        this.customerName = customerName;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return "Bank Account";
    }

    public double calculateInterest() {
        return 0.0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return false;
        }

        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Invalid amount or insufficient balance.");
            return false;
        }

        balance -= amount;
        return true;
    }

    public void displayAccount() {
        System.out.println("Account ID: " + accountId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Balance: " + balance);
    }
}