import java.util.Scanner;

import dao.UserDAO;
import dao.AdminDAO;

import model.User;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n================================");
            System.out.println("       HEALTH CAMP PORTAL");
            System.out.println("================================");

            System.out.println("1. User Registration");
            System.out.println("2. User Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // USER REGISTRATION

                case 1:

                    System.out.println("\n----- USER REGISTRATION -----");

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    User user = new User(name, email, password, phone);

                    UserDAO userDao = new UserDAO();

                    boolean registerResult = userDao.registerUser(user);

                    if (registerResult) {

                        System.out.println("\nRegistration Successful!");

                    } else {

                        System.out.println("\nRegistration Failed!");
                    }

                    break;

                // USER LOGIN

                case 2:

                    System.out.println("\n----- USER LOGIN -----");

                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPassword = sc.nextLine();

                    UserDAO loginDao = new UserDAO();

                    boolean loginResult =
                            loginDao.loginUser(loginEmail, loginPassword);

                    if (loginResult) {

                        System.out.println("\nLogin Successful!");

                        int userId =
                                loginDao.getUserId(loginEmail, loginPassword);

                        UserDashboard.showDashboard(sc, userId);

                    } else {

                        System.out.println("\nInvalid Email or Password!");
                    }

                    break;

                // ADMIN LOGIN

                case 3:

                    System.out.println("\n----- ADMIN LOGIN -----");

                    System.out.print("Enter Admin Email: ");
                    String adminEmail = sc.nextLine();

                    System.out.print("Enter Admin Password: ");
                    String adminPassword = sc.nextLine();

                    AdminDAO adminDao = new AdminDAO();

                    boolean adminResult =
                            adminDao.loginAdmin(adminEmail, adminPassword);

                    if (adminResult) {

                        System.out.println("\nAdmin Login Successful!");

                        AdminDashboard.showDashboard(sc);

                    } else {

                        System.out.println("\nInvalid Admin Credentials!");
                    }

                    break;

                // EXIT

                case 4:

                    System.out.println("\nThank you for using Health Camp Portal!");

                    sc.close();

                    return;

                default:

                    System.out.println("\nInvalid Choice!");
            }
        }
    }
}
