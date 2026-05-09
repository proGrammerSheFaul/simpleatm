import java.io.*;
import java.util.Scanner;

class Account {
    private int balance;
    private int pin;

    public Account(int pin, int balance) {
        this.pin = pin;
        this.balance = balance;
    }

    public int getPin() {
        return pin;
    }

    public boolean checkPin(int inputPin) {
        return inputPin == pin;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        balance += amount;
        System.out.println("$" + amount + " deposited successfully.");
    }

    public void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("$" + amount + " withdrawn successfully.");
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

public class ATM {
    private static final String FILE_NAME = "account.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account user = loadAccount();

        if (user == null) {
            // First-time setup
            System.out.print("Set your PIN: ");
            int pin = sc.nextInt();
            System.out.print("Set initial balance: $");
            int balance = sc.nextInt();
            user = new Account(pin, balance);
            saveAccount(user);
            System.out.println("Account setup completed!\n");
        }

        System.out.println("===== Welcome to ATM =====");
        System.out.print("Enter your PIN: ");
        int inputPin = sc.nextInt();

        if (user.checkPin(inputPin)) {
            int choice;
            do {
                System.out.println("\n1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Exit");
                System.out.print("Choose an option: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.println("Current Balance: $" + user.getBalance());
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: $");
                        int dep = sc.nextInt();
                        user.deposit(dep);
                        saveAccount(user);
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: $");
                        int wit = sc.nextInt();
                        user.withdraw(wit);
                        saveAccount(user);
                        break;
                    case 4:
                        System.out.println("Thank you for using ATM. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } while (choice != 4);
        } else {
            System.out.println("Incorrect PIN! Access denied.");
        }

        sc.close();
    }

    // Load account from file
    private static Account loadAccount() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            int pin = Integer.parseInt(br.readLine());
            int balance = Integer.parseInt(br.readLine());
            return new Account(pin, balance);
        } catch (Exception e) {
            return null; // File not found or error
        }
    }

    // Save account to file
    private static void saveAccount(Account user) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            bw.write(String.valueOf(user.getPin()));
            bw.newLine();
            bw.write(String.valueOf(user.getBalance()));
        } catch (IOException e) {
            System.out.println("Error saving account data!");
        }
    }
}