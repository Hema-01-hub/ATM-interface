import java.util.ArrayList;
import java.util.Scanner;

// BankAccount class = Data Vault / Logic class
class BankAccount {
    private String accountHolder;
    private int pin;
    private double balance;
    private ArrayList<String> transactionHistory = new ArrayList<>();

    public BankAccount(String accountHolder, int pin, double initialBalance) {
        this.accountHolder = accountHolder;
        this.pin = pin;
        this.balance = initialBalance;
        transactionHistory.add("Account created with balance: " + initialBalance);
    }

    // PIN validation
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Deposit method with valid amount checking
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println(" Invalid amount! Deposit amount must be greater than 0.");
            return;
        }

        balance += amount;
        transactionHistory.add("Deposited: " + amount);
        System.out.println("Amount deposited successfully!");
    }

    // Withdraw method with sufficient balance checking
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount! Withdrawal amount must be greater than 0.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            transactionHistory.add("Failed withdrawal attempt: " + amount);
            return;
        }

        balance -= amount;
        transactionHistory.add("Withdrawn: " + amount);
        System.out.println("Please collect your cash.");
    }

    // Balance check method
    public void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }

    // Transaction history feature
    public void showTransactionHistory() {
        System.out.println("\nTransaction History:");
        for (String transaction : transactionHistory) {
            System.out.println("➡ " + transaction);
        }
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}

// ATM class = Interface / UI class
class ATM {
    private Scanner sc = new Scanner(System.in);
    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    // Safe integer input
    private int getValidInt(String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.next();
            }
        }
    }

    // Safe amount input
    private double getValidAmount(String message) {
        while (true) {
            System.out.print(message);

            if (sc.hasNextDouble()) {
                return sc.nextDouble();
            } else {
                System.out.println("Invalid input! Please enter a valid amount.");
                sc.next();
            }
        }
    }

    // Login system
    public boolean login() {
        System.out.println("==================================");
        System.out.println("        WELCOME TO JAVA ATM       ");
        System.out.println("==================================");

        int attempts = 3;

        while (attempts > 0) {
            int enteredPin = getValidInt("Enter your 4-digit PIN: ");

            if (account.validatePin(enteredPin)) {
                System.out.println("Login successful!");
                System.out.println("Welcome, " + account.getAccountHolder() + "!");
                return true;
            } else {
                attempts--;
                System.out.println("Wrong PIN! Attempts left: " + attempts);
            }
        }

        System.out.println("Account locked due to 3 wrong attempts.");
        return false;
    }

    // Main ATM menu
    public void start() {
        if (!login()) {
            return;
        }

        int choice;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.println("==============================");

            choice = getValidInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    double depositAmount = getValidAmount("Enter deposit amount: ");
                    account.deposit(depositAmount);
                    break;

                case 2:
                    double withdrawAmount = getValidAmount("Enter withdrawal amount: ");
                    account.withdraw(withdrawAmount);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    account.showTransactionHistory();
                    break;

                case 5:
                    System.out.println("Thank you for using Java ATM!");
                    break;

                default:
                    System.out.println("Invalid choice! Please choose 1 to 5.");
            }

        } while (choice != 5);
    }
}

// Main class
public class ATMInterface {
    public static void main(String[] args) {

        // Creating bank account object
        BankAccount userAccount = new BankAccount("Hema Krishna Sree", 1234, 5000.00);

        // Creating ATM object
        ATM atm = new ATM(userAccount);

        // Starting ATM system
        atm.start();
    }
}
