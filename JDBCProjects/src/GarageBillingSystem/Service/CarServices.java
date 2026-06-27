package GarageBillingSystem.Service;

import GarageBillingSystem.DbConfig;
import GarageBillingSystem.Entity.Car;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CarServices {


    public List<Car> viewCarServices()throws SQLException
    {
        List<Car> list = new ArrayList<>();

        Connection connection = DbConfig.getConnection();
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery("select * from service");
        while (rs.next())
        {
            list.add(new Car(rs.getInt("id"),rs.getString("description"),rs.getDouble("cost")));
        }
        return list;
    }

  }
