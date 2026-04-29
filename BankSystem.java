import java.util.*;

class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;
    private boolean isActive;

    // Constructor
    public BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.isActive = true;
    }

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isActive() {
        return isActive;
    }

    // Deposit
    public void deposit(double amount) {
        if (isActive && amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. New balance: " + balance);
        } else {
            System.out.println("Invalid deposit or account is closed.");
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (isActive && amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("Withdrawal successful. Remaining balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal or insufficient balance.");
        }
    }

    // Close Account Feature
    public void closeAccount() {
        if (!isActive) {
            System.out.println("Account is already closed.");
            return;
        }

        if (balance != 0) {
            System.out.println("Account cannot be closed. Balance must be zero.");
            return;
        }

        isActive = false;
        System.out.println("Account closed successfully.");
    }

    // Display Details
    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + accountHolder);
        System.out.println("Balance: " + balance);
        System.out.println("Status: " + (isActive ? "ACTIVE" : "CLOSED"));
        System.out.println("---------------------------");
    }
}

public class BankSystem {
    private static Map<Integer, BankAccount> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Account");
            System.out.println("5. Close Account");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> display();
                case 5 -> closeAccount();
                case 6 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        accounts.put(accNo, new BankAccount(accNo, name, balance));
        System.out.println("Account created successfully!");
    }

    private static BankAccount getAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        BankAccount acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
        }
        return acc;
    }

    private static void deposit() {
        BankAccount acc = getAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();
            acc.deposit(amt);
        }
    }

    private static void withdraw() {
        BankAccount acc = getAccount();
        if (acc != null) {
            System.out.print("Enter amount: ");
            double amt = sc.nextDouble();
            acc.withdraw(amt);
        }
    }

    private static void display() {
        BankAccount acc = getAccount();
        if (acc != null) {
            acc.display();
        }
    }

    private static void closeAccount() {
        BankAccount acc = getAccount();
        if (acc != null) {
            acc.closeAccount();
        }
    }
}