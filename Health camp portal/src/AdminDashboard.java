import java.sql.Date;
import java.util.ArrayList;
import java.util.Scanner;

import dao.CampDAO;
import model.Camp;

public class AdminDashboard {

    public static void showDashboard(Scanner sc) {

        CampDAO dao = new CampDAO();

        while (true) {

            System.out.println("\n================================");
            System.out.println("        ADMIN DASHBOARD");
            System.out.println("================================");

            System.out.println("1. View All Health Camps");
            System.out.println("2. Add New Health Camp");
            System.out.println("3. Update Health Camp");
            System.out.println("4. Delete Health Camp");
            System.out.println("5. Logout");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // VIEW CAMPS

                case 1:

                    System.out.println("\n----- ALL HEALTH CAMPS -----");

                    ArrayList<Camp> camps = dao.getAllCamps();

                    if (camps.isEmpty()) {

                        System.out.println("No Camps Available!");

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

                // ADD CAMP

                case 2:

                    System.out.println("\n----- ADD NEW HEALTH CAMP -----");

                    System.out.print("Enter Camp Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Camp Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Location: ");
                    String location = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctor = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String description = sc.nextLine();

                    try {

                        Date campDate = Date.valueOf(date);

                        Camp newCamp = new Camp(
                            0,
                            name,
                            campDate,
                            location,
                            doctor,
                            description
                        );

                        boolean result = dao.addCamp(newCamp);

                        if (result) {

                            System.out.println("\nCamp Added Successfully!");

                        } else {

                            System.out.println("\nCamp Addition Failed!");
                        }

                    } catch (IllegalArgumentException e) {

                        System.out.println("Invalid Date Format! Use YYYY-MM-DD.");
                    }

                    break;

                // UPDATE CAMP

                case 3:

                    System.out.println("\n----- UPDATE HEALTH CAMP -----");

                    System.out.print("Enter Camp ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Camp Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Camp Date (YYYY-MM-DD): ");
                    String newDate = sc.nextLine();

                    System.out.print("Enter New Location: ");
                    String newLocation = sc.nextLine();

                    System.out.print("Enter New Doctor Name: ");
                    String newDoctor = sc.nextLine();

                    System.out.print("Enter New Description: ");
                    String newDescription = sc.nextLine();

                    try {

                        Date updatedDate = Date.valueOf(newDate);

                        Camp updatedCamp = new Camp(
                            updateId,
                            newName,
                            updatedDate,
                            newLocation,
                            newDoctor,
                            newDescription
                        );

                        boolean updateResult = dao.updateCamp(updatedCamp);

                        if (updateResult) {

                            System.out.println("\nCamp Updated Successfully!");

                        } else {

                            System.out.println("\nCamp Not Found!");
                        }

                    } catch (IllegalArgumentException e) {

                        System.out.println("Invalid Date Format! Use YYYY-MM-DD.");
                    }

                    break;

                // DELETE CAMP

                case 4:

                    System.out.println("\n----- DELETE HEALTH CAMP -----");

                    System.out.print("Enter Camp ID: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();

                    boolean deleteResult = dao.deleteCamp(deleteId);

                    if (deleteResult) {

                        System.out.println("\nCamp Deleted Successfully!");

                    } else {

                        System.out.println("\nCamp Deletion Failed!");
                        System.out.println("Camp Not Found or Has Registrations.");
                    }

                    break;

                // LOGOUT

                case 5:

                    System.out.println("\nAdmin Logged Out!");

                    return;

                default:

                    System.out.println("\nInvalid Choice!");
            }
        }
    }
}