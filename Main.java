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

        System.out.println("===== CREATE ACCOUNT =====");

        System.out.print("Enter Account ID: ");
        int accountId = sc.nextInt();

        // Check duplicate Account ID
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
            System.out.println("Account ID: " + account.accountId);
            System.out.println("Name: " + account.name);
            System.out.println("Balance: " + account.balance);
        }

        sc.close();
    }
}