package Driver;

import db.DBConnection;
import service.CustomerService;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        DBConnection.initializeDatabase();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=== Hotel Reservation System ===");
            System.out.println("1. Create Reservation");
            System.out.println("2. View Reservations");
            System.out.println("3. Get Room No for Customer");
            System.out.println("4. Update Reservation");
            System.out.println("5. Delete Reservation");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int num = sc.nextInt();
            sc.nextLine();

            switch (num) {
                case 1: CustomerService.createReservations(sc); break;
                case 2: CustomerService.getAllReservations(sc); break;
                case 3: CustomerService.getRoomByCustomers(sc); break;
                case 4: CustomerService.updateReservations(sc); break;
                case 5: CustomerService.deleteReservation(sc); break;
                case 6:System.out.println("Goodbye!");break;
                default:System.out.println("Invalid option.");
            }
        }
    }
}
