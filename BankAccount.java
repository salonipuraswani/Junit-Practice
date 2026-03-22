public class BankAccount {

    public int deposit(int balance, int amount) {
        return balance + amount;
    }

    public int withdraw(int balance, int amount) {
        return balance - amount;
    }

    public boolean isMinimumBalance(int balance) {
        return balance >= 1000;
    }

    public String getAccountHolder() {
        return "John";
    }

    public int divideBalance(int a, int b) {
        return a / b;
    }
}