public class CurrentAccount extends BankAccount{
    public CurrentAccount(String name, int accountNumber, double balance){
        super(name,accountNumber,balance);
    }

    @Override
    public void Withdrawn(double amount){
        double servicecharge = 50;
        System.out.println("Service charge is"+servicecharge);
        super.Withdrawn(amount);
    }
}
