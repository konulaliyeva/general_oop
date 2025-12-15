abstract class BankAccount {
    private double balance;
    BankAccount(double balance) {
        this.balance = balance;
    }

    abstract void withdraw(double amount);
    abstract void deposit(double amount);

    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;

    }
}
