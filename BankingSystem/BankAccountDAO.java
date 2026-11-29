
package BankingSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BankAccountDAO {

    public void insertAccount(BankAccount account) {
        String sql = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, account.getAccountType());
            ps.setDouble(4, account.getBalance());

            ps.executeUpdate();
            System.out.println("Account created successfully!");

        } catch (SQLException e) {
            System.out.println("Insert failed: " + e.getMessage());
        }
    }

    public BankAccount searchAccount(int id) {
        String sql = "SELECT * FROM bank_accounts WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String name = rs.getString("customerName");
                String type = rs.getString("accountType");
                double balance = rs.getDouble("balance");

                if ("Savings".equalsIgnoreCase(type)) {
                    return new SavingsAccount(id, name, balance);
                } else if ("Current".equalsIgnoreCase(type)) {
                    return new CurrentAccount(id, name, balance);
                }
            }

        } catch (SQLException e) {
            System.out.println("Search failed: " + e.getMessage());
        }

        return null;
    }

    public void updateBalance(int id, double balance) {
        String sql =
            "UPDATE bank_accounts SET balance = ? WHERE accountId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setInt(2, id);

            if (ps.executeUpdate() > 0) {
                System.out.println("Balance updated successfully!");
            } else {
                System.out.println("Account not found.");
            }

        } catch (SQLException e) {
            System.out.println("Update failed: " + e.getMessage());
        }
    }

    public void deposit(int id, double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Enter a valid deposit amount.");
            return;
        }

        BankAccount account = searchAccount(id);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        updateBalance(id, account.getBalance() + amount);
    }

    public void withdraw(int id, double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Enter a valid withdrawal amount.");
            return;
        }

        BankAccount account = searchAccount(id);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        if (amount > account.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        updateBalance(id, account.getBalance() - amount);
    }
}
