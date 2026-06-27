package HotelReservationSystem;

import HotelReservationSystem.Entity.Reservations;
import HotelReservationSystem.Service.ReservationServices;

import java.sql.SQLException;
import java.util.Scanner;

public class Apps {

  private final static Scanner sc = new Scanner(System.in);
   private final static ReservationServices services = new ReservationServices();

    public static void main(String[] args) throws SQLException {

        System.out.println("-------------------WelCome To Hotel Reservation System-------------------");
        while (true)
        {
            System.out.println("1. Create Reservation");
            System.out.println("2. View All Reservation");
            System.out.println("3. Get Room Number");
            System.out.println("4. Update Reservation");
            System.out.println("5. Delete Reservation");
            System.out.println("6. Exits");
            System.out.println("Enter the Choice : ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case  1 :
                    reserveRoom();
                    break;
                case 2 :
                    viewAllReservation();
                    break;
                case 3:
                    getRoomNumber();
                    break;
                case 4 :
                    updateReservation();
                    break;
                case 5 :
                    deleteReservation();
                    break;
                case 6:
                    exits();
                default:
                    System.out.println("Enter the Valid Choice.........");
            }
        }

    }


    public static void reserveRoom()throws SQLException
    {
        System.out.println("Enter the Guest Name");
        String guestName = sc.next();
        System.out.println("Enter the Room Number : ");
        int room_number = sc.nextInt();
        System.out.println("Enter the Contact : ");
        String contact = sc.next();

        services.createReservation(new Reservations(guestName,room_number,contact));

        System.out.println("Room Reserved Successfully");
    }

    public static void viewAllReservation()throws SQLException
    {
        services.viewAllReservation();
    }

    public static void getRoomNumber()throws SQLException
    {
        System.out.println("Enter the contact of guest : ");
        String contact = sc.next();

        services.GetRoomNumber(contact);
    }

    public static void updateReservation()throws SQLException
    {
        System.out.println("Enter the Reservation id to update Name,contact,roomNumber:");
        int id = sc.nextInt();

        System.out.println("Enter the Guest Name");
        String guestName = sc.next();
        System.out.println("Enter the Room Number : ");
        int room_number = sc.nextInt();
        System.out.println("Enter the Contact : ");
        String contact = sc.next();

        services.UpdateReservation(guestName,room_number,contact,id);

    }

    public static void deleteReservation()throws SQLException
    {
        System.out.println("Enter the guest Contact to delete Reservation :");
        String contact = sc.next();
        services.deleteReservation(contact);
    }

    public static void exits()
    {
        System.out.println("Thanks for Visiting..........");
        System.exit(0);
    }
}
