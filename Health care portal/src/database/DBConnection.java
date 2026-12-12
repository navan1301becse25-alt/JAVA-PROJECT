package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/healthcare_db";
        String username = "root";
        String password = "navan@2222";

        Connection con = DriverManager.getConnection(url, username, password);

        return con;
    }
}