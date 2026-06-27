package GarageBillingSystem;

import GarageBillingSystem.Entity.Customer;
import GarageBillingSystem.Entity.Vehicle;
import GarageBillingSystem.Service.BillingService;
import GarageBillingSystem.Service.CarServices;
import GarageBillingSystem.Service.VehicleService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws SQLException {

        Scanner sc = new Scanner(System.in);
        BillingService service = new BillingService();
        VehicleService vehicleService = new VehicleService();
        CarServices carServices = new CarServices();

        while (true)
        {
            System.out.println("1. Add Customer");
            System.out.println("2. Generate Invoice");
            System.out.println("3  ShowInvoice");
            System.out.println("4. Show Invoice");
            System.out.println("5. Exits");
            System.out.println("Enter the Choice : ");
            int choice = sc.nextInt();

            switch (choice)
            {
                case 1:

                    System.out.print("Customer Name : ");
                    String name = sc.next();
                    System.out.print("Enter Phone : ");
                    sc.nextLine();
                    String phone = sc.next();
                    service.customerService.addCustomer(new Customer(0,name,phone));

                    System.out.println(service.customerService.getAllUser());

                    System.out.println("Customer Added Successfully.............");
                    System.out.println("------------------------------------------------------------");
                    System.out.print("Enter the Customer id : ");
                    int customerId = sc.nextInt();
                    System.out.print("Enter the Vehicle number of customer: ");
                    String VNumber = sc.next();
                    System.out.print("Enter the Vehicle Model : ");
                    String model = sc.next();
                    vehicleService.addVehicle(new Vehicle(customerId,VNumber,model));

                    System.out.println("Vehicle Added Successfully... with Vehicle Number "+VNumber+ " And Customer Name : "+name);

                    break;

                case 2:

                    System.out.println(service.customerService.getAllUser());
                    System.out.println("----------------------------------------------------");
                    System.out.println(vehicleService.viewAllVehicles());
                    System.out.println("-----------------------------------------------------");
                    System.out.println("services for all Cars ");
                    System.out.println(carServices.viewCarServices());

                    System.out.println("Enetr the Customer id : ");
                    int cid = sc.nextInt();
                    System.out.println("Enter the Vehicle Id : ");
                    int vid = sc.nextInt();
                    System.out.println("Enetr the number of services : ");
                    int n = sc.nextInt();
                    List<Integer> sids = new ArrayList<>();
                    for (int i = 0;i<n;i++)
                    {
                        System.out.println("Enter the service ids ");
                        sids.add(sc.nextInt());
                    }
                    service.createInvoice(cid,vid,sids);
                    break;

                case 3 :

                    System.out.println(service.customerService.getAllUser());
                    System.out.println("-------------------------------------------------");
                    System.out.println("Enter the customer Id to see Invoice : ");
                    int CuId = sc.nextInt();
                    service.invoiceService.getInvoice(CuId);

                case 4:
                    service.showAllInvoices();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
                    break;
            }
        }
    }

}
