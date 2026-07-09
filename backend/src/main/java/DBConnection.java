package backend.src.main.java;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // URL ke aage jdbc: lagana zaroori hota hai Java JDBC connectivity ke liye
    private static final String URL = "jdbc:mysql://mysql.railway.internal:3306/railway"; 

    // Railway 'MYSQLUSER'
    private static final String USER = "root"; 

    // Railway 'MYSQLPASSWORD'
    private static final String PASSWORD = "lXTHzxRdxeminUBhdFctvobHBmMRtDke"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }
        return conn;
    }
}