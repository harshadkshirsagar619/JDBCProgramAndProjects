package HotelReservationSystem.Service;

import GarageBillingSystem.DbConfig;
import HotelReservationSystem.DBConfig;
import HotelReservationSystem.Entity.Reservations;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservationServices {

    public void createReservation(Reservations reservations)throws SQLException
    {
        Connection connection = DBConfig.getConnection();
        String query = "insert into reservation(guest_name,room_number,contact) values(?,?,?)";
        PreparedStatement ps = connection.prepareStatement(query);

        ps.setString(1,reservations.getGuest_name());
        ps.setInt(2,reservations.getRoom_number());
        ps.setString(3,reservations.getContact());
        ps.executeUpdate();

        ps.close();
        connection.close();
    }

    public void viewAllReservation()throws  SQLException
    {
        List<Reservations> list = new ArrayList<>();
        Connection connection = DBConfig.getConnection();
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery("select * from reservation");
        while (rs.next())
        {
            int reservationId = rs.getInt("reservation_id");
            String guest_name = rs.getString("guest_name");
            int room_number = rs.getInt("room_number");
            String contact = rs.getString("contact") ;
            String reservation_date = rs.getTimestamp("reservation_date").toString();

            System.out.println(reservationId+" | Guest Name : "+guest_name+" | Room Number : "+room_number+" | Contact : "+contact+" | Date : "+reservation_date +"\n");

        }
    }

    public void GetRoomNumber(String contact)throws SQLException
    {
        Connection connection = DBConfig.getConnection();
        PreparedStatement ps = connection.prepareStatement("Select * from reservation where contact = ?");

        ps.setString(1,contact);
        ResultSet rs = ps.executeQuery();
        while (rs.next())
        {
            int reservationId = rs.getInt("reservation_id");
            String guest_name = rs.getString("guest_name");
            int room_number = rs.getInt("room_number");
            String contact1 = rs.getString("contact") ;
            String reservation_date = rs.getTimestamp("reservation_date").toString();

            System.out.println(reservationId+" | Guest Name : "+guest_name+" | Room Number : "+room_number+" | Contact : "+contact1+" | Date : "+reservation_date +"\n");

        }

        ps.close();
        connection.close();
    }

    public void UpdateReservation(String guest_name,int room_number,String contact,int id)throws SQLException
    {
        Connection connection = DBConfig.getConnection();
        PreparedStatement ps = connection.prepareStatement("update reservation set guest_name = ?,room_number = ?,contact = ? where reservation_id = ?");
        ps.setString(1,guest_name);
        ps.setInt(2,room_number);
        ps.setString(3,contact);
        ps.setInt(4,id);
        int rows = ps.executeUpdate();
        if (rows > 0)
        {
            System.out.println("Updated Successfully");
        }else {
            System.out.println("Not Updated ");
        }

        ps.close();
        connection.close();

    }

    public void deleteReservation(String contact)throws SQLException
    {
        Connection connection = DBConfig.getConnection();
        PreparedStatement ps = connection.prepareStatement("delete from reservation where contact = ?");
        ps.setString(1,contact);
        int delete = ps.executeUpdate();
        if (delete >= 1)
        {
            System.out.println("Reservation Deleted Successfully");
        }else {
            System.out.println("Reservation Not deleted");
        }

        ps.close();
        connection.close();
    }
}
