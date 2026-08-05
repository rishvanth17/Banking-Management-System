import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection {
    public static Connection getConnection() throws Exception{
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "rishvanth@2006";

        Connection con = DriverManager.getConnection(url,username,password);
        return con;


    }
}
