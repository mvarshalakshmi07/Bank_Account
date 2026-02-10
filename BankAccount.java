// BankAccount
import java.util.*;

class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public void displayAccount() {
        System.out.println("Account Details");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BankManagement {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int accNo = s.nextInt();
        s.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = s.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = s.nextDouble();

        BankAccount account = new BankAccount(accNo, name, balance);

        boolean exit = false;
        while (!exit) {
            System.out.println("1. Deposit  2. Withdraw  3. Display Account  4. Exit");
            System.out.print("Choose an option: ");
            int choice = s.nextInt();

            if (choice == 1) {
                System.out.print("Enter amount to deposit: ");
                double depositAmount = s.nextDouble();
                account.deposit(depositAmount);
            } else if (choice == 2) {
                System.out.print("Enter amount to withdraw: ");
                double withdrawAmount = s.nextDouble();
                account.withdraw(withdrawAmount);
            } else if (choice == 3) {
                account.displayAccount();
            } else if (choice == 4) {
                exit = true;
                System.out.println("Exiting...");
            } else {
                System.out.println("Invalid option!");
            }
        }
    }
}
