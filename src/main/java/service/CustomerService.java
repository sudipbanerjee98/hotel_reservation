package service;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Reservation;
import repository.ReservationRepository;

public class CustomerService {
	public static void createReservations(Scanner sc) throws ClassNotFoundException, SQLException
	{
		 System.out.print("Customer Name: ");
         String name = sc.nextLine();
         System.out.print("Room Number: ");
         int room = sc.nextInt();
         System.out.print("Check-in (YYYY-MM-DD): ");
         Date in = Date.valueOf(sc.next());
         System.out.print("Check-out (YYYY-MM-DD): ");
         Date out = Date.valueOf(sc.next());
         ReservationRepository.createReservation(new Reservation(name, room, in, out));
	}

	public static void getAllReservations(Scanner sc) throws ClassNotFoundException, SQLException {
        List<Reservation> list = ReservationRepository.getAllReservations();
        System.out.println(list);
	}
	public static void getRoomByCustomers(Scanner sc) throws ClassNotFoundException, SQLException
	{
        System.out.print("Customer Name: ");
        String custName = sc.nextLine();
        Integer roomNo = ReservationRepository.getRoomByCustomer(custName);
        if (roomNo != null)
            System.out.println("Room No: " + roomNo);
        else
            System.out.println("Customer not found.");
	}
	public static void updateReservations(Scanner sc) throws ClassNotFoundException, SQLException
	{
        System.out.print("Reservation ID to update: ");
        int id = sc.nextInt();
        System.out.print("New Check-out (YYYY-MM-DD): ");
        Date date = Date.valueOf(sc.next());
        ReservationRepository.updateReservation(id, date);
	}
	public static void deleteReservation(Scanner sc) throws ClassNotFoundException, SQLException
	{
        System.out.print("Reservation ID to delete: ");
        int delId = sc.nextInt();
        ReservationRepository.deleteReservation(delId);
	}
}
