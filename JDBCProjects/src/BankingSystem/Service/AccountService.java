package BankingSystem.Service;

import BankingSystem.DbConfiguration;
import BankingSystem.Entiry.Account;
import com.mysql.cj.jdbc.CallableStatementWrapper;

import java.sql.*;

public class AccountService {

    public void open_account(Account account)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        PreparedStatement ps = connection.prepareStatement("insert into accounts(full_name,email,balance,security_pin) values (?,?,?,?)");
        ps.setString(1,account.getFull_name());
        ps.setString(2,account.getEmail());
        ps.setInt(3,account.getBalance());
        ps.setString(4,account.getSecurity_pin());
        int rowsAffected = ps.executeUpdate();
        if (rowsAffected>0)
        {
            System.out.println("Account open Successfully....");
        }else {
            System.out.println("Account failed to Open");
        }
    }

    public void getAccount(String email)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        PreparedStatement ps = connection.prepareStatement("select * from accounts where email = ?");
        ps.setString(1,email);
        ResultSet rs= ps.executeQuery();
        if (rs.next())
        {
            System.out.println("Account Number : "+rs.getInt("account_number")+ " Full name : "+rs.getString("full_name")
                            +" Email : "+rs.getString("email")+" | Balance : "+rs.getInt("balance"));
        }else {
            System.out.println("Email Does not Exits");
        }
    }

    public int generateAccountNumber(int AccNumber,int account_number)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        Statement s = connection.createStatement();
        ResultSet rs = s.executeQuery("select account_number from accounts order by account_number desc limit 1");
        if (rs.next())
        {
            int last_account_number = rs.getInt("account_number");
            return last_account_number+1;
        }else {
            return 10000100;
        }
    }

    public void account_exits(String email)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        PreparedStatement ps = connection.prepareStatement("select account_number from accounts where email = ?");
        ps.setString(1,email);
        ResultSet rs = ps.executeQuery();
        if (rs.next())
        {
            System.out.println("Account Exits : "+rs.getInt("account_number"));
        }else {
            System.out.println("account Not exits");
        }
    }
}
