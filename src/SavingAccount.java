public class SavingAccount extends BankAccount {
    double limit = 1000;
    SavingAccount(double amount) {
        super(amount);
    }
    @Override
    void withdraw(double amount) {
        if(limit > amount) {
            System.out.println("Not allowed to withdraw!");
        }
        else if(getBalance()<=0 && getBalance() < amount){
            System.out.println("Insufficient funds!");
        }
        else{
            setBalance(getBalance()-amount);
            System.out.println("Successfully withdrew!");

        }
    }
    void deposit(double amount) {
        setBalance(getBalance()+amount);
        System.out.println("Successfully deposited!");

    }
}
