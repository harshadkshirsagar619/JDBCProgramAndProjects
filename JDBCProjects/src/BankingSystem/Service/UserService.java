package BankingSystem.Service;

import BankingSystem.DbConfiguration;
import BankingSystem.Entiry.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService {

    public void register(User user)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        PreparedStatement ps = connection.prepareStatement("insert into user (full_name,email,password) values (?,?,?)");
        ps.setString(1,user.getFull_name());
        ps.setString(2,user.getEmail());
        ps.setString(3,user.getPassword());
        int affectedRows = ps.executeUpdate();
        if (affectedRows > 0)
        {
            System.out.println("Registration Done Successfully");
        }else {
            System.out.println("Registration Failed");
        }
        ps.close();
        connection.close();
    }

    public String login(String email,String password)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        PreparedStatement ps = connection.prepareStatement("select * from user where email = ? and password = ?");
        ps.setString(1,email);
        ps.setString(2,password);
        ResultSet rs = ps.executeQuery();
        if (rs.next())
        {
            return "User Email :"+email +" Login Successfully";
        }else {
            return "Enter the valid Email or password";
        }
    }

    public boolean user_exits(String email)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        PreparedStatement ps = connection.prepareStatement("select * from user where email = ?");
        ps.setString(1,email);
        ResultSet rs = ps.executeQuery();
        if (rs.next())
        {
            return true;
        }else {
            System.out.println("User Not Exits For this Email : "+email);
            return false;
        }
    }
}
