public class BankAccount {
    private double balance;
    public BankAccount(double initbalance){
        this.balance=initbalance;
    }
    public double getBalance(){
        return balance;
    }
    public void withdraw(double amount) throws InsufficientFundsException{
        if(amount>balance){
            double shortfall=amount-balance;
            throw new InsufficientFundsException(shortfall);
        }
        balance-=amount;
    }
}
