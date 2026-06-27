package BankingSystem.Service;

import BankingSystem.DbConfiguration;
import BankingSystem.Entiry.Account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountManager {


    public void credit_money(int amount,String security_pin)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        connection.setAutoCommit(false);
        PreparedStatement statement = connection.prepareStatement("select * from accounts where security_pin = ?");
        statement.setString(1,security_pin);
        ResultSet rs = statement.executeQuery();
        while (rs.next())
        {
            System.out.println(rs.getInt("account_number")+" | "+rs.getString("full_name")+" | "+
                    rs.getString("email")+" | "+rs.getInt("balance"));
        }


        PreparedStatement ps = connection.prepareStatement("update accounts set balance = balance + ? where security_pin = ?");
        ps.setInt(1,amount);
        ps.setString(2,security_pin);
        int rowAffected = ps.executeUpdate();
        if (rowAffected>0)
        {
            System.out.println("Rs : "+amount+" credited");
            connection.commit();
            connection.setAutoCommit(true);
        }else {
            System.out.println("Transaction Failed");
            connection.rollback();
        }

    }

    public void debit_money(int amount,String security_pin)throws SQLException
    {
        Connection connection = DbConfiguration.getConnection();
        connection.setAutoCommit(false);
        PreparedStatement statement = connection.prepareStatement("select * from accounts where security_pin = ?");
        statement.setString(1,security_pin);
        ResultSet rs = statement.executeQuery();
        while (rs.next())
        {
            System.out.println(rs.getInt("account_number")+" | "+rs.getString("full_name")+" | "+
                    rs.getString("email")+" | "+rs.getInt("balance"));
        }


        PreparedStatement ps = connection.prepareStatement("update accounts set balance = balance - ? where security_pin = ?");
        ps.setInt(1,amount);
        ps.setString(2,security_pin);
        int rowAffected = ps.executeUpdate();
        if (rowAffected>0)
        {
            System.out.println("Rs : "+amount+" Debited ");
            connection.commit();
            connection.setAutoCommit(true);
        }else {
            System.out.println("Transaction Failed");
            connection.rollback();
        }

    }

    public void checkBalance(String email ,String  security_pin) throws SQLException
    {
            Connection connection = DbConfiguration.getConnection();
            PreparedStatement ps = connection.prepareStatement("select balance from accounts where security_pin = ?");
            ps.setString(1,security_pin);
            ResultSet set = ps.executeQuery();
            while (set.next())
            {
                int account_number = set.getInt("account_number");
                String fullName = set.getString("full_name");
                int balances = set.getInt("balance");

                System.out.println("AccountNumber : "+account_number+ " Full Name : "+fullName+ " Available Balance : "+balances);
            }
    }


}
