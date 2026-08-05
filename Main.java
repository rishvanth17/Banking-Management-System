import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class Main {
    public static void main(String[] args) throws Exception {
        Scanner s = new Scanner(System.in);
        Connection con = DBConnection.getConnection();
        System.out.println("Database Connected Sucessfully");
        // MENU
        while (true) {
            System.out.println("   --- ACCOUNT DETAILS  ---");
            System.out.println("1.CREATE BANK ACCOUNT");
            System.out.println("2.DEPOSIT");
            System.out.println("3.WITHDRAWN");
            System.out.println("4.BALANCE");
            System.out.println("5.Account Details");
            System.out.println("6.Delete Account");
            System.out.println("7.Exit");
            System.out.println("Enter your Choice:");

            int choice = s.nextInt();

            switch (choice) {
                case 1: {
                    System.out.println("CREATE ACCOUNT");

                    System.out.println("      ---CHOOSE ACCOUNT TYPE---      ");
                    System.out.println("1.Savings Account");
                    System.out.println("2.Curent Account");

                    int accountType = s.nextInt();
                    s.nextLine();
                    System.out.println("Enter Name:");
                    String name = s.nextLine();
                    System.out.println("Account Number");
                    int a_no = s.nextInt();
                    if (accountType == 1) {
                        SavingsAccount account = new SavingsAccount(name, a_no, 0);
                        PreparedStatement ps;
                        String query ="Insert into bank_account(name,account_number,balance,account_type)Values(?,?,?,?)";
                        ps = con.prepareStatement(query);
                        ps.setString(1,name);
                        ps.setInt(2,a_no);
                        ps.setDouble(3,0);
                        ps.setString(4,"Savings");
                        int rows =  ps.executeUpdate();
                        if(rows>0) {
                            System.out.println("Savings Account Created Sucessfully");
                        } else{
                            System.out.println("Current Account Creatio Failed");
                        }
                    } else if (accountType == 2) {
                        CurrentAccount account = new CurrentAccount(name, a_no, 0);
                        PreparedStatement ps;
                        String query = "Insert into bank_account(name,account_number,balance,account_type)Values(?,?,?,?)";
                        ps = con.prepareStatement(query);
                        ps.setString(1, name);
                        ps.setInt(2, a_no);
                        ps.setDouble(3, 0);
                        ps.setString(4, "Current");
                        int rows = ps.executeUpdate();
                        if (rows > 0) {
                            System.out.println("Current Account Created Sucessfully");
                        } else {
                            System.out.println("Current Account Creation Failed");
                        }
                        s.nextLine();
                        break;
                    }
                }
                case 2: {
                    System.out.println("Enter AccountNumber");
                    int a_no = s.nextInt();
                            System.out.println("Enter a Amount to Deposit");
                            double amount = s.nextDouble();
                            String query = "Update bank_account Set balance = balance + ? where account_number = ?";
                            PreparedStatement ps = con.prepareStatement(query);
                            ps.setDouble(1,amount);
                            ps.setInt(2,a_no);
                            int rows =ps.executeUpdate();
                            if(rows>0){
                            System.out.println("Amount Deposited Sucessfully");
                        } else {
                                System.out.println("Account not Found");
                            }


                    break;
                }
                case 3: {
                    System.out.println("Enter your Account Number");
                    int a_no = s.nextInt();
                    System.out.println("Enter Amount to withdrawn:");
                    double amount = s.nextDouble();
                    String query = "select  balance from bank_account where account_number=?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1,a_no);
                    ResultSet rs  = ps.executeQuery();
                    if(rs.next()) {
                        double balance = rs.getDouble("balance");
                        if (balance >= amount) {
                            String query1 = "Update bank_account Set balance = balance - ? where account_number = ?";
                            PreparedStatement ps1 = con.prepareStatement(query1);
                            ps1.setDouble(1, amount);
                            ps1.setInt(2, a_no);
                            int rows = ps1.executeUpdate();
                            if (rows > 0) {
                                System.out.println("Amount Withdrawn Sucessfully");
                            }
                        }else {
                                System.out.println("Insufficient Balance");
                            }
                    } else {
                            System.out.println("Account not Found");
                        }

                            break;
                        }

                case 4: {
                    System.out.println("Enter your Account Number");
                    int a_no = s.nextInt();
                    String query = "select  balance from bank_account where account_number=?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1,a_no);
                    ResultSet rs = ps.executeQuery();
                    if(rs.next()){
                        double balance = rs.getDouble("balance");
                        System.out.println("Current Balance :"+balance);
                    } else{
                        System.out.println("Account not Found");
                    }
                    break;
                }
                case 5: {
                    System.out.println("Enter Account Number");
                    int a_no = s.nextInt();
                    String query = "select  * from bank_account where account_number=?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1,a_no);
                    ResultSet rs = ps.executeQuery();
                    while (rs.next()) {
                        System.out.println("Name: " + rs.getString("name"));
                        System.out.println("Account Number: " + rs.getInt("account_number"));
                        System.out.println("Balance: " + rs.getDouble("balance"));
                        System.out.println("Account Type: " + rs.getString("account_type"));
                        System.out.println("--------------------------------");

                    }
                    break;
                }
                case 6:{
                    System.out.println("Enter Account number :");
                    int a_no = s.nextInt();
                    String query = "Delete from bank_account where account_number = ?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1,a_no);
                    int rows = ps.executeUpdate();
                    if(rows>0) {
                        System.out.println("Account Deleted Sucessfully");
                    } else {
                        System.out.println("Account not Deleted");
                    }

                   break;


                }
                case 7:{
                    System.out.println("Thank you");
                    con.close();
                    s.close();
                    return ;
                }

            }
        }

    }
}