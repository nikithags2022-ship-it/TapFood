package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection connect() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/tapfood",
                "root",
                "Nikitha@123"
            );

            System.out.println("Database Connected");

        } catch(Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}