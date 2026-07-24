import java.sql.*;

public class dbconnection {
    static final String url = "jdbc:mysql://localhost:3306/adsl";
    static final String user = "root";
    static final String password = "Vaibhav";

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, user, password);
    }
}