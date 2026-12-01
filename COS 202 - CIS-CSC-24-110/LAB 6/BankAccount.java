//DANLADI THEOPHILUS TIBWANGA
//CIS/CSC/24/110
//Department: COMPUTER SCIENCE
//Task 6.4


public class BankAccount {
    // Private instance variables
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            System.out.println("Initial balance cannot be negative. Setting to 0.0.");
            this.balance = 0.0;
        }
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Error: Deposit amount must be positive.");
        }
    }

    // Withdraw method with overdraft protection
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Error: Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println(
                    "Overdraft denied! Attempted to withdraw $" + amount + " with only $" + balance + " available.");
        } else {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        }
    }

    // Overriding toString() to print account details easily
    @Override
    public String toString() {
        return "BankAccount [Account=" + accountNumber + ", Holder=" + accountHolder + ", Balance=$" + balance + "]";
    }

    // Main method to test all operations
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-101", "Jane Doe", 500.0);
        System.out.println("Initial Account: " + account);

        System.out.println("\n--- Step 1: Deposit ---");
        account.deposit(250.0);
        System.out.println(account);

        System.out.println("\n--- Step 2: Valid Withdrawal ---");
        account.withdraw(300.0);
        System.out.println(account);

        System.out.println("\n--- Step 3: Overdraft Attempt ---");
        account.withdraw(600.0);
        System.out.println(account);
    }
}
