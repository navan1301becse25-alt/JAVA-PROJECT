import java.util.ArrayList;
import java.util.Scanner;

import dao.CampDAO;
import dao.RegistrationDAO;

import model.Camp;
import model.MyRegistration;

public class UserDashboard {

    public static void showDashboard(Scanner sc, int userId) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("        USER DASHBOARD");
            System.out.println("================================");

            System.out.println("1. View Health Camps");
            System.out.println("2. Register for Health Camp");
            System.out.println("3. View My Registrations");
            System.out.println("4. Cancel Registration");
            System.out.println("5. Logout");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // VIEW HEALTH CAMPS

                case 1:

                    System.out.println("\n----- AVAILABLE HEALTH CAMPS -----");

                    CampDAO campDao = new CampDAO();

                    ArrayList<Camp> camps = campDao.getAllCamps();

                    if (camps.isEmpty()) {

                        System.out.println("No Health Camps Available!");

                    } else {

                        for (Camp camp : camps) {

                            System.out.println("\nCamp ID: " + camp.getCampId());
                            System.out.println("Camp Name: " + camp.getCampName());
                            System.out.println("Date: " + camp.getCampDate());
                            System.out.println("Location: " + camp.getLocation());
                            System.out.println("Doctor: " + camp.getDoctorName());
                            System.out.println("Description: " + camp.getDescription());

                            System.out.println("--------------------------------");
                        }
                    }

                    break;

                // REGISTER FOR HEALTH CAMP

                case 2:

                    System.out.println("\n----- CAMP REGISTRATION -----");

                    System.out.print("Enter Camp ID: ");

                    int campId = sc.nextInt();
                    sc.nextLine();

                    RegistrationDAO registrationDao = new RegistrationDAO();

                    boolean result = registrationDao.registerForCamp(userId, campId);

                    if (result) {

                        System.out.println("\nHealth Camp Registration Successful!");

                    } else {

                        System.out.println("\nRegistration Failed!");
                        System.out.println("Invalid Camp ID or Already Registered.");
                    }

                    break;

                // VIEW MY REGISTRATIONS

                case 3:

                    System.out.println("\n----- MY REGISTRATIONS -----");

                    RegistrationDAO viewDao = new RegistrationDAO();

                    ArrayList<MyRegistration> myRegistrations =
                            viewDao.getMyRegistrations(userId);

                    if (myRegistrations.isEmpty()) {

                        System.out.println("You have not registered for any camps.");

                    } else {

                        for (MyRegistration registration : myRegistrations) {

                            System.out.println("\nRegistration ID: "
                                    + registration.getRegistrationId());

                            System.out.println("Camp Name: "
                                    + registration.getCampName());

                            System.out.println("Camp Date: "
                                    + registration.getCampDate());

                            System.out.println("Location: "
                                    + registration.getLocation());

                            System.out.println("Doctor: "
                                    + registration.getDoctorName());

                            System.out.println("Registration Date: "
                                    + registration.getRegistrationDate());

                            System.out.println("--------------------------------");
                        }
                    }

                    break;

                // CANCEL REGISTRATION

                case 4:

                    System.out.println("\n----- CANCEL REGISTRATION -----");

                    System.out.print("Enter Registration ID: ");

                    int registrationId = sc.nextInt();
                    sc.nextLine();

                    RegistrationDAO cancelDao = new RegistrationDAO();

                    boolean cancelResult =
                            cancelDao.cancelRegistration(registrationId, userId);

                    if (cancelResult) {

                        System.out.println("\nRegistration Cancelled Successfully!");

                    } else {

                        System.out.println("\nCancellation Failed!");
                        System.out.println("Invalid Registration ID.");
                    }

                    break;

                // LOGOUT

                case 5:

                    System.out.println("\nLogging Out...");

                    return;

                default:

                    System.out.println("\nInvalid Choice!");
            }
        }
    }
}