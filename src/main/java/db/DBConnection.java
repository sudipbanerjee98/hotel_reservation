package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public static Connection getConnection() throws ClassNotFoundException, SQLException {
          Class.forName("com.mysql.cj.jdbc.Driver");
          Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel?createDatabaseIfNotExist=true","root","root");
          return connection;
    }
    public static void initializeDatabase() throws SQLException, ClassNotFoundException {
        Connection conn = getConnection();
        conn.createStatement().execute( "CREATE TABLE reservation (id INT PRIMARY KEY,customer_name VARCHAR(100) NOT NULL, room_number INT NOT NULL, check_in DATE NOT NULL,check_out DATE NOT NULL)");
    }
}
