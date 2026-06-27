package BankingSystem;

import BankingSystem.Entiry.Account;
import BankingSystem.Entiry.User;
import BankingSystem.Service.AccountManager;
import BankingSystem.Service.AccountService;
import BankingSystem.Service.UserService;

import java.sql.SQLException;
import java.util.Scanner;

public class App {

    private static final  Scanner sc = new Scanner(System.in);

    private static final UserService user = new UserService();

    private static final AccountManager accountManager = new AccountManager();

    private static final AccountService accountservice = new AccountService();

    public static void main(String[] args) throws SQLException {

        System.out.println("------------Welcome To Banking System-------------------");

        while (true) {
            System.out.println();
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exits");
            System.out.println("Enter the Choice : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:

                    System.out.println("Enter the Email : ");
                    String email = sc.next();
                    user.user_exits(email);
                    System.out.println();
                    System.out.println("Enter the Full Name : ");
                    String fullName = sc.next();
                    System.out.println("Enter the password : ");
                    sc.nextLine();
                    String password = sc.next();

                    user.register(new User(fullName, email, password));
                    break;

                case 2:

                    System.out.println("Enter the email : ");
                    String emails = sc.next();
                    System.out.println("Enter the Password : ");
                    String Password = sc.next();

                    user.login(emails, Password);

                    if (!user.user_exits(emails)) {
                        System.out.println("");
                        System.out.println("---------------Account Menu-----------------------");
                        System.out.println();
                        System.out.println("1. Open Account");
                        System.out.println("2. Get Account");
                        System.out.println("3. Account exits");
                        System.out.println("4. logout");
                        System.out.println("Enter the choice : ");
                        int Choice = sc.nextInt();

                        switch (Choice) {
                            case 1:
                                System.out.println("Enter the full name:");
                                String full_name = sc.next();
                                System.out.println("Enter the Initial Balance : ");
                                int balance = sc.nextInt();
                                System.out.println("Enter the security Pin for Account");
                                String pass = sc.next();

                                accountservice.open_account(new Account(full_name, emails, balance, pass));

                                if (user.user_exits(emails)) {
                                    System.out.println();
                                    System.out.println("-----------------------Account Services-------------------");
                                    System.out.println();
                                    System.out.println("1. CreditMoney");
                                    System.out.println("2. debitMoney");
                                    System.out.println("3. checkBalance");
                                    System.out.println("Enter the choice : ");
                                    int c = sc.nextInt();

                                    switch (c) {
                                        case 1:
                                            System.out.println("Enter the Security Pin");
                                            String pin = sc.next();
                                            System.out.println("Enter the Amount to credit : ");
                                            int amount = sc.nextInt();

                                            accountManager.credit_money(amount, pin);
                                            break;

                                        case 2:
                                            System.out.println("");
                                            System.out.println("Enter the Security Pin");
                                            String pins = sc.next();
                                            System.out.println("Enter the Amount to credit : ");
                                            int amount1 = sc.nextInt();

                                            accountManager.debit_money(amount1, pins);
                                            break;

                                        case 3:
                                            System.out.println("Enter the Email : ");
                                            String Email = sc.next();
                                            System.out.println("Enter the security_pin : ");
                                            String Pin = sc.next();

                                            accountManager.checkBalance(Email, Pin);
                                            break;

                                        default:
                                            System.out.println("Enter the Valid Choice");

                                    }
                                }
                                break;

                            case 2:

                                accountservice.getAccount(emails);
                                break;

                            case 3:

                                accountservice.account_exits(emails);
                                break;
                            case 4:
                                System.exit(0);
                            default:
                                System.out.println("Enter the valid Choice");
                        }

                    }

                case 3:
                    System.out.println("Thanks For Using Bank System");
                    System.exit(0);
                default:
                    System.out.println("Enter the valid choice");
            }

        }
    }
}
