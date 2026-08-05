public class SavingsAccount extends BankAccount{

    public SavingsAccount(String name, int accountNumber, double balance) {
        super(name, accountNumber, balance);
    }

    @Override
    public void Withdrawn(double amount){
        if(getBalance()-amount>=1000){
            super.Withdrawn(amount);
        }
        else{
            System.out.println("Minimum Balance Should be 1000");
        }
    }
}
