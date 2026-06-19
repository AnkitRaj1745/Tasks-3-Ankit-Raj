import java.util.Scanner;

// Bank Account Class
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    // Deposit Method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        }
    }

    // Check Balance Method
    public double getBalance() {
        return balance;
    }
}

// ATM Class
class ATM {
    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void displayMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    public void performTransaction(int choice, Scanner sc) {
        double amount;

        switch (choice) {
            case 1:
                System.out.println("Current Balance: ₹" + account.getBalance());
                break;

            case 2:
                System.out.print("Enter amount to deposit: ₹");
                amount = sc.nextDouble();
                account.deposit(amount);
                break;

            case 3:
                System.out.print("Enter amount to withdraw: ₹");
                amount = sc.nextDouble();
                account.withdraw(amount);
                break;

            case 4:
                System.out.println("Thank you for using the ATM!");
                break;

            default:
                System.out.println("Invalid choice! Please try again.");
        }
    }
}

// Main Class
public class ATMINTERFACE {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initial Balance
        BankAccount userAccount = new BankAccount(10000);

        ATM atm = new ATM(userAccount);

        int choice;

        do {
            atm.displayMenu();
            choice = sc.nextInt();

            atm.performTransaction(choice, sc);

        } while (choice != 4);

        sc.close();
    }
}