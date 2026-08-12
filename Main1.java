import java.util.HashMap;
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

public class Main1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashMap<Integer, Account> accounts = new HashMap<>();

        // Create Account
        System.out.println("===== CREATE ACCOUNT =====");

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        if (accounts.containsKey(accountId)) {
            System.out.println("Account ID already exists!");
        } else {
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            Account account = new Account(accountId, name, balance);
            accounts.put(accountId, account);

            System.out.println("Account created successfully!");
        }

        // Deposit
        System.out.println("\n===== DEPOSIT =====");

        System.out.print("Enter Account ID: ");
        int depositId = sc.nextInt();

        Account depositAccount = accounts.get(depositId);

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
                System.out.println("Current Balance: " + depositAccount.balance);
            }
        }

        // Withdraw
        System.out.println("\n===== WITHDRAW =====");

        System.out.print("Enter Account ID: ");
        int withdrawId = sc.nextInt();

        Account withdrawAccount = accounts.get(withdrawId);

        if (withdrawAccount == null) {
            System.out.println("Account not found!");
        } else {
            System.out.print("Enter Withdraw Amount: ");
            double withdrawAmount = sc.nextDouble();

            if (withdrawAmount <= 0) {
                System.out.println("Invalid withdraw amount!");
            } else if (withdrawAmount > withdrawAccount.balance) {
                System.out.println("Insufficient balance!");
            } else {
                withdrawAccount.balance =
                        withdrawAccount.balance - withdrawAmount;

                System.out.println("Amount withdrawn successfully!");
                System.out.println("Current Balance: "
                        + withdrawAccount.balance);
            }
        }

        // Check Bank Balance
        System.out.println("\n===== CHECK BANK BALANCE =====");

        System.out.print("Enter Account ID: ");
        int balanceId = sc.nextInt();

        Account balanceAccount = accounts.get(balanceId);

        if (balanceAccount == null) {
            System.out.println("Account not found!");
        } else {
            System.out.println("Account ID: " + balanceAccount.accountId);
            System.out.println("Name: " + balanceAccount.name);
            System.out.println("Bank Balance: " + balanceAccount.balance);
        }

        sc.close();
    }
}