import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // 1. Railway ke Variables tab se 'MYSQL_URL' ka poora link yahan paste karein (XXXXX ki jagah apna port number)
    private static final String URL = "mysql://root:lXTHzxRdxeminUBhdFctvobHBmMRtDke@mysql.railway.internal:3306/railway"; 

    // 2. Railway ke 'MYSQLUSER' ki value (jo root hai)
    private static final String USER = "root"; 

    // 3. Railway ke 'MYSQLPASSWORD' ka lamba sa code yahan paste karein
    private static final String PASSWORD = "lXTHzxRdxeminUBhdFctvobHBmMRtDke"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}