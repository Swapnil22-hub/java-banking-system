import java.util.ArrayList;
import java.util.List;

/**
 * Represents a simple bank account supporting deposits, withdrawals,
 * transfers, and transaction history tracking.
 */
class BankAccount {

    private final int accountNo;
    private final String name;
    private double balance;
    private final List<String> transactions;

    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = Math.max(0.0, balance);
        this.transactions = new ArrayList<>();
        this.transactions.add("Account opened with balance: Rs. " + this.balance);
    }

    public int getAccountNo() {
        return accountNo;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: Rs. " + amount + " | Balance: Rs. " + balance);
            System.out.println("Deposit Successful: Rs. " + amount);
            return true;
        }
        System.out.println("Enter a valid deposit amount!");
        return false;
    }

    boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount!");
            return false;
        }
        if (amount <= balance) {
            balance -= amount;
            transactions.add("Withdrew: Rs. " + amount + " | Balance: Rs. " + balance);
            System.out.println("Withdrawal Successful: Rs. " + amount);
            return true;
        }
        System.out.println("Transaction Failed! Insufficient Balance.");
        return false;
    }

    boolean transfer(BankAccount recipient, double amount) {
        if (recipient == null || recipient == this) {
            System.out.println("Transfer Failed! Invalid recipient account.");
            return false;
        }
        if (amount <= 0) {
            System.out.println("Enter a valid transfer amount!");
            return false;
        }
        if (amount > balance) {
            System.out.println("Transfer Failed! Insufficient Balance.");
            return false;
        }

        balance -= amount;
        recipient.balance += amount;
        transactions.add("Transferred Rs. " + amount + " to " + recipient.name + " (#" + recipient.accountNo + ") | Balance: Rs. " + balance);
        recipient.transactions.add("Received Rs. " + amount + " from " + name + " (#" + accountNo + ") | Balance: Rs. " + recipient.balance);
        System.out.println("Transfer Successful: Rs. " + amount + " to " + recipient.name);
        return true;
    }

    void checkBalance() {
        System.out.println("Available Balance: Rs. " + balance);
    }

    void displayDetails() {
        System.out.println("\n------ Account Information ------");
        System.out.println("Account Number : " + accountNo);
        System.out.println("Account Holder : " + name);
        System.out.println("Account Balance: Rs. " + balance);
        System.out.println("---------------------------------");
    }

    void printTransactionHistory() {
        System.out.println("\n--- Transaction History (" + name + " #" + accountNo + ") ---");
        for (String entry : transactions) {
            System.out.println("- " + entry);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount user1 = new BankAccount(301, "Aarav", 10000);
        BankAccount user2 = new BankAccount(302, "Sneha", 15000);
        BankAccount user3 = new BankAccount(303, "Rohan", 7500);

        System.out.println("========== BANK SYSTEM ==========");

        user1.displayDetails();
        user1.deposit(2500);
        user1.withdraw(1500);
        user1.checkBalance();

        user2.displayDetails();
        user2.deposit(3000);
        user2.withdraw(20000);
        user2.checkBalance();

        user3.displayDetails();
        user3.withdraw(1000);
        user3.deposit(2000);
        user3.checkBalance();

        System.out.println("\n--- Account Transfer ---");
        user1.transfer(user3, 2000);
        user1.printTransactionHistory();
        user3.printTransactionHistory();

        System.out.println("\n===== All Transactions Completed =====");
    }
}
