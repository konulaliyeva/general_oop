public class CheckingAccount extends BankAccount {
    CheckingAccount(double amount) {
        super(amount);
    }
    @Override
    void withdraw(double amount) {
       if(getBalance()<=0 && getBalance() < amount){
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
