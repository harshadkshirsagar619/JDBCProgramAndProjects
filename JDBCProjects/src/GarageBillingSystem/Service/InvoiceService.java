package GarageBillingSystem.Service;

import GarageBillingSystem.DbConfig;
import GarageBillingSystem.Entity.Invoice;

import java.io.Flushable;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {

    public void addInvoice(Invoice invoice)throws SQLException
    {
        Connection connection = DbConfig.getConnection();
        String query = "insert into invoices (customer_id,vehicle_id,service_id) values(?,?,?)";
        PreparedStatement ps = connection.prepareStatement(query);
        ps.setInt(1,invoice.getCustomer_id());
        ps.setInt(2,invoice.getVehicle_id());
        ps.setInt(3,invoice.getService_id());
        ps.executeUpdate();

        ps.close();
        connection.close();
    }

    public List<Invoice> getAllInvoice()throws SQLException
    {
        List<Invoice> list = new ArrayList<>();
        Connection connection = DbConfig.getConnection();
        Statement statement = connection.createStatement();
        String query = "select * from invoices";
        ResultSet rs = statement.executeQuery(query);
        while (rs.next())
        {
            list.add(new Invoice(rs.getInt("id"),
                    rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"),
                    rs.getInt("service_id")));
        }
        return list;
    }

    public void getInvoice(int id)throws SQLException
    {
        List<Invoice> list = new ArrayList<>();
        Connection connection = DbConfig.getConnection();
        PreparedStatement ps = connection.prepareStatement("select * from invoices where id = ?");
        ps.setInt(1,id);
        ResultSet rs = ps.executeQuery();


        while (rs.next())
        {
            System.out.println(list.add(new Invoice(rs.getInt("id"),rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"),rs.getInt("service_id"))));
        }

    }

}
