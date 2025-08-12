package repository;

import db.DBConnection;
import model.Reservation;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class ReservationRepository {
    public static void createReservation(Reservation res) throws ClassNotFoundException, SQLException {
        Connection connection = DBConnection.getConnection(); 
        PreparedStatement preparestatement = connection.prepareStatement("insert into reservation (customer_name, room_number, check_in, check_out) values (?, ?, ?, ?)");
        preparestatement.setString(1, res.getCustomerName());
        preparestatement.setInt(2, res.getRoomNumber());
        preparestatement.setDate(3, res.getCheckIn());
        preparestatement.setDate(4, res.getCheckOut());
        preparestatement.execute();
        System.out.println("Data saved sucessfully .");
    }
    public static List<Reservation> getAllReservations() throws ClassNotFoundException, SQLException {
             List<Reservation> list = new ArrayList<Reservation>();
             Connection connnection = DBConnection.getConnection();
             Statement statement = connnection.createStatement();
             ResultSet resultSet = statement.executeQuery("select * from reservation");

             while (resultSet.next()) 
             {
              list.add(new Reservation(resultSet.getInt("id"),resultSet.getString("customer_name"),resultSet.getInt("room_number"),resultSet.getDate("check_in"),resultSet.getDate("check_out")));
             }      
        return list;
    }
    public static Integer getRoomByCustomer(String name) throws ClassNotFoundException, SQLException {
            Connection connnection = DBConnection.getConnection(); 
        	PreparedStatement preparestatement = connnection.prepareStatement("select room_number from reservation where customer_name = ?");
            preparestatement.setString(1, name);
            ResultSet rs = preparestatement.executeQuery();
            if (rs.next())
            	{
            	  return rs.getInt("room_number");
            	}
                return null;
    }
    public static void updateReservation(int id, Date check_out) throws ClassNotFoundException, SQLException {
            Connection con = DBConnection.getConnection(); 
        	PreparedStatement preparestatement = con.prepareStatement("update reservation set check_out = ? where id = ?"); 
            preparestatement.setDate(1, check_out);
            preparestatement.setInt(2, id);
            int rows = preparestatement.executeUpdate();
            if(rows>0)
            {
            	System.out.println(" data updated sucessfully ");
            }
            else
            {
              System.out.println("Not found.");
            }
        }     
  
    public static void deleteReservation(int id) throws ClassNotFoundException, SQLException {
            Connection con = DBConnection.getConnection(); 
        	PreparedStatement preparestatement = con.prepareStatement("delete from reservation where id = ?"); 
            preparestatement.setInt(1, id);
            int rows = preparestatement.executeUpdate();
            if(rows>0)
            {
            	System.out.println(" data deleted sucessfully");
            }
            else
            {
              System.out.println("Not found.");
            }
    }
}
