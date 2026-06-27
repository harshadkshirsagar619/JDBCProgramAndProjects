package GarageBillingSystem.Service;

import GarageBillingSystem.DbConfig;
import GarageBillingSystem.Entity.Vehicle;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleService {

    public void addVehicle(Vehicle vehicle)throws SQLException
    {
        Connection connection = DbConfig.getConnection();
        PreparedStatement statement = connection.prepareStatement("insert into vehicle (customer_id,numberplate,model) values (?,?,?)");
        statement.setInt(1,vehicle.getCustomer_id());
        statement.setString(2,vehicle.getNumberPlate());
        statement.setString(3,vehicle.getModel());
        statement.executeUpdate();

        statement.close();
        connection.close();
    }

    public List<Vehicle> viewAllVehicles()throws  SQLException
    {
        List<Vehicle> list = new ArrayList<>();
        Connection connection = DbConfig.getConnection();
        Statement statement = connection.createStatement();
        String query = "select * from vehicle";
        ResultSet rs = statement.executeQuery(query);
        while (rs.next())
        {
            list.add(new Vehicle(rs.getInt("customer_id"),rs.getString("numberplate"),rs.getString("model")));
        }
     return list;
    }

    public void removeVehicle(int id)throws SQLException
    {
        Connection connection = DbConfig.getConnection();
        PreparedStatement ps = connection.prepareStatement("delete from vehicle where id = ?");
        ps.setInt(1,id);
        ps.close();
        connection.close();

    }
}
