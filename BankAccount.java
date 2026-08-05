public class BankAccount {
    private String name;
    private int accountNumber;
    private double balance;

    public BankAccount(String name,int accountNumber,double balance){
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
       this.accountNumber = accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
    public void Deposit(double amount){
        if(amount>0){
            balance = balance+amount;
            System.out.println("Amount is sucessfully Deposited");
            System.out.println("Current Balance = "+balance);
        }
        else{
            System.out.println("Invalid Amount");
        }
    }
    public void Withdrawn(double amount){
        if(amount>0){
            if(balance>=amount){
                balance = balance-amount;
                System.out.println(" Amount Withdrawn Sucessfully");
                System.out.println("Balance Amount :"+balance);
            }
            else{
                System.out.println("Insufficient Balance");
            }
        }
        else{
            System.out.println("Invalid Amount");
        }
    }
    public void displayAccount(){
        System.out.println("Name :"+name);
        System.out.println("Account Number :"+accountNumber);
        System.out.println("Balance :"+balance);
    }


}
