package GarageBillingSystem.Service;

import GarageBillingSystem.DbConfig;
import GarageBillingSystem.Entity.Customer;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    public void addCustomer(Customer customer) throws SQLException
    {
        Connection connection = DbConfig.getConnection();
        String querry = "insert into customer (name,phone) values (?,?)";
        PreparedStatement ps = connection.prepareStatement(querry);
        ps.setString(1,customer.getName());
        ps.setString(2,customer.getPhone());
        ps.executeUpdate();

        ps.close();
        connection.close();
    }
    public List<Customer> getAllUser() throws SQLException
    {
        List<Customer> list = new ArrayList<>();
        Connection connection = DbConfig.getConnection();

        Statement st = connection.createStatement();
        String querry = "select * from customer";
        ResultSet rs = st.executeQuery(querry);
        while (rs.next())
        {
            list.add(new Customer(rs.getInt("id"),rs.getString("name"),rs.getString("phone")));
        }
        return list;
    }

    public void removeCustomer(int id) throws SQLException
    {
        Connection connection = DbConfig.getConnection();
        String querry = "delete from customer where id = ?";
        PreparedStatement ps = connection.prepareStatement(querry);
        ps.setInt(1,id);
        ps.executeUpdate();

        ps.close();
        connection.close();
    }
}
