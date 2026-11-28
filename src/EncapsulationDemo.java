public class EncapsulationDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(100);
        account.deposit(50);
        boolean withdrawalSuccessful = account.withdraw(30);

        System.out.println("Withdrawal successful: " + withdrawalSuccessful);
        System.out.println("Balance: $" + account.getBalance());
    }
}

class BankAccount {
    private int balance;

    BankAccount(int openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        balance = openingBalance;
    }

    void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    boolean withdraw(int amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    int getBalance() {
        return balance;
    }
}