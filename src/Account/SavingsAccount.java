package Account;

public class SavingsAccount extends BankAccount{
    private double accountBalance;
    public SavingsAccount(double amount){
        this.accountBalance=amount;
    }
    @Override
    public double getAccountBalance(){
        return accountBalance;
    }
    @Override
    public void setAccountBalance(double newBalance){
        if(newBalance<0){
            System.out.println("Balance cannot be lessthan zero");
        }
        else {
            this.accountBalance=this.accountBalance+newBalance;
        }
    }
}
