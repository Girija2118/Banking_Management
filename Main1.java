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
            System.out.println("Account ID: " + account.accountId);
            System.out.println("Name: " + account.name);
            System.out.println("Balance: " + account.balance);
        }

        sc.close();
    }
}