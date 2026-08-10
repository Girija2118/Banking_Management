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
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        // Create Account
        System.out.println("===== CREATE ACCOUNT =====");

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        boolean exists = false;

        for (Account acc : accounts) {
            if (acc.accountId == accountId) {
                exists = true;
                break;
            }
        }

        if (exists) {
            System.out.println("Account ID already exists!");
        } else {
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            Account account = new Account(accountId, name, balance);
            accounts.add(account);

            System.out.println("Account created successfully!");
        }

        // Deposit
        System.out.println("\n===== DEPOSIT =====");

        System.out.print("Enter Account ID: ");
        int depositId = sc.nextInt();

        Account depositAccount = null;

        for (Account acc : accounts) {
            if (acc.accountId == depositId) {
                depositAccount = acc;
                break;
            }
        }

        if (depositAccount == null) {
            System.out.println("Account not found!");
        } else {
            System.out.print("Enter Deposit Amount: ");
            double amount = sc.nextDouble();

            if (amount <= 0) {
                System.out.println("Invalid deposit amount!");
            } else {
                depositAccount.balance = depositAccount.balance + amount;

                System.out.println("Amount deposited successfully!");
                System.out.println("Account ID: " + depositAccount.accountId);
                System.out.println("Name: " + depositAccount.name);
                System.out.println("Current Balance: " + depositAccount.balance);
            }
        }

        sc.close();
    }
}