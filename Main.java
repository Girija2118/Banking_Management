import java.util.ArrayList;
import java.util.Scanner;

class Account {
    int accountId;
    String name;
    double balance;

    Account(int accountId, String name, double balance) {
        this.accountId = accountId;
        this.name = name;
        this.balance = balance;
    }
}

public class Main {

    static ArrayList<Account> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Bank Balance");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    deposit();
                    break;

                case 3:
                    withdraw();
                    break;

                case 4:
                    checkBalance();
                    break;

                case 5:
                    System.out.println("Thank you for using Banking Management System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Create Account
    static void createAccount() {

        System.out.println("\n===== CREATE ACCOUNT =====");

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        for (Account acc : accounts) {
            if (acc.accountId == accountId) {
                System.out.println("Account ID already exists!");
                return;
            }
        }

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        if (balance < 0) {
            System.out.println("Invalid balance!");
            return;
        }

        Account account = new Account(accountId, name, balance);
        accounts.add(account);

        System.out.println("Account created successfully!");
    }

    // Deposit
    static void deposit() {

        System.out.println("\n===== DEPOSIT =====");

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Deposit Amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        account.balance = account.balance + amount;

        System.out.println("Amount deposited successfully!");
        System.out.println("Current Balance: " + account.balance);
    }

    // Withdraw
    static void withdraw() {

        System.out.println("\n===== WITHDRAW =====");

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.print("Enter Withdraw Amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid withdraw amount!");
        } else if (amount > account.balance) {
            System.out.println("Insufficient balance!");
        } else {
            account.balance = account.balance - amount;

            System.out.println("Amount withdrawn successfully!");
            System.out.println("Current Balance: " + account.balance);
        }
    }

    // Check Balance
    static void checkBalance() {

        System.out.println("\n===== CHECK BANK BALANCE =====");

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Account ID: " + account.accountId);
        System.out.println("Name: " + account.name);
        System.out.println("Bank Balance: " + account.balance);
    }

    // Find Account
    static Account findAccount(int accountId) {

        for (Account acc : accounts) {
            if (acc.accountId == accountId) {
                return acc;
            }
        }

        return null;
    }
}