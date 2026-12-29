class BankAccount {

    private int accountNumber;
    private double balance;

    // Constructor
    BankAccount(int accNo, double initialBalance) {
        accountNumber = accNo;

        if (initialBalance >= 0) {
            balance = initialBalance;
        } else {
            balance = 0;
        }
    }

    // Accessor methods
    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Mutator method
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
            System.out.println("Balance updated successfully.");
        } else {
            System.out.println("Error: Balance cannot be negative.");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Invalid withdrawal.");
        }
    }
}

public class BankAccountDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(1001, 5000);

        System.out.println("Account Number: "
                + account.getAccountNumber());

        System.out.println("Initial Balance: "
                + account.getBalance());

        account.deposit(2000);

        System.out.println("After Deposit: "
                + account.getBalance());

        account.withdraw(1000);

        System.out.println("After Withdrawal: "
                + account.getBalance());

        // Test negative balance
        account.setBalance(-500);

        System.out.println("Final Balance: "
                + account.getBalance());

        // Test excessive withdrawal
        account.withdraw(10000);

        System.out.println("Available Balance: "
                + account.getBalance());
    }
}