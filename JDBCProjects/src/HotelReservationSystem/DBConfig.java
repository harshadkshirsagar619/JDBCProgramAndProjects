package HotelReservationSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConfig {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/Hotel_DataBase";

    private static final String username = "root";

    private static final String password = "hmk@2004";

    public static Connection getConnection()throws SQLException
    {
        return  DriverManager.getConnection(url,username,password);
    }
}
