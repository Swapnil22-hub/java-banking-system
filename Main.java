
class BankAccount {

    int accountNo;
    String name;
    double balance;

    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit Successful: Rs. " + amount);
        } else {
            System.out.println("Enter a valid deposit amount!");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid withdrawal amount!");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful: Rs. " + amount);
        } else {
            System.out.println("Transaction Failed! Insufficient Balance.");
        }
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

        System.out.println("\n===== All Transactions Completed =====");
    }
}
