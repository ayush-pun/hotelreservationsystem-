package hotelreservationsystem;
import jdk.dynalink.beans.StaticClass;

import javax.swing.plaf.nimbus.State;
import java.sql.*;
import java.util.Scanner;

public class HotelReservationSystem {
    private static final String url = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String password = "";
    private static final String username = "root";

    static void main() throws SQLException, ClassNotFoundException {
        try {
            Class.forName("com.mysql.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connection established sucessfully !!!");
            while (true) {
                System.out.println("welcome to Hotel Reservation System!!");
                Scanner sc = new Scanner(System.in);
                System.out.println("1.New reservation");
                System.out.println("2.view reservation");
                System.out.println("3.Delete reservation");
                System.out.println("4.Update reservation");
                System.out.println("5.Check reservation");
                System.out.println("0.Exit");

                System.out.println("choose the option : ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 0:
                        sc.close();
                        return;
                    case 1:
                        reserveRoom(con, sc);//we dont define the class here because it make java understand that it is creating the new object of the Connection or Scanner
                        break;

                    case 2:
                        viewReservation(con);
                        break;

                    case 3:
                        deleteReservation(con,sc);
                        break;

                    case 4:
                        updateReservation(con,sc);
                        break;

                    case 5:
                        checkReservation(con,sc);
                        break;

                    default:
                        System.out.println("invalid choice try again!!");
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    //we need to define the type of the object the method is getting
    public static void reserveRoom(Connection con, Scanner sc) {
        System.out.println("enter the guest name : ");
        String guest_name = sc.next();

        System.out.println("enter the contact number : ");
        String contact_number = sc.next();

        System.out.println("enter the room number you want to allocate : ");
        int room_number = sc.nextInt();

        /*if (roomAlreadyBooked(con, room_number)) {
            System.out.println("Room already booked! Choose another room.");
            return;  // stop execution
        }*/

        while (roomAlreadyBooked(con, room_number)) {
            System.out.println(" Room already booked! Enter another room number:");
            room_number = sc.nextInt();
        }

        String query = "insert into reservations (guest_name, room_number, contact_number)" + "values ('" + guest_name + "'," + room_number + ",'" + contact_number + "')";

        try {
            Statement stmt = con.createStatement();
            int re = stmt.executeUpdate(query);

            if (re > 0) {
                System.out.println("insertion sucessful !!!" + re + " rows(s) were affected");
            } else {
                System.out.println("insertion failed !!!!");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static boolean roomAlreadyBooked(Connection con, int room_number) {
        String query = "SELECT room_number FROM reservations WHERE room_number = " + room_number;

        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            return rs.next(); // true if room exists
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static void viewReservation(Connection con) {
        String query1 = "select * from reservations;";
        try {
            Statement stmt1 = con.createStatement();
            ResultSet re1 = stmt1.executeQuery(query1);

            while (re1.next()) {
                int reservation_id = re1.getInt("reservation_id");
                String guest_name = re1.getString("guest_name");
                int room_number = re1.getInt("room_number");
                String contact_number = re1.getString("contact_number");
                Timestamp reservation_date = re1.getTimestamp("reservation_date");

                System.out.println("RESERVATION ID : " + reservation_id);
                System.out.println("GUEST NAME : " + guest_name);
                System.out.println("ROOM NUMBER : " + room_number);
                System.out.println("CONTACT NUMBER : " + contact_number);
                System.out.println("RESERVATION DATE : " + reservation_date);
            }


        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteReservation(Connection con,Scanner sc){
        System.out.println("enter the reservation_id of the guest you want to delete : ");
        int reservation_id = sc.nextInt();

        if (!reservationExists(con, reservation_id)) {
            System.out.println(" Reservation ID does not exist.");
            return;
        }

        String query2 = "delete from reservations where reservation_id = '" + reservation_id + "';";

        try{
            Statement stmt2 = con.createStatement();
            int re2 = stmt2.executeUpdate(query2);

            if(re2>0){
                System.out.println("the deletion was successful!! and the reservation_id : "+reservation_id+" was removed from the database");
            }else{
                System.out.println("the deletion was unsuccessful!!!");
            }

        }catch (SQLException e){
            System.out.println((e.getMessage()));
        }
    }

    public static boolean reservationExists(Connection con, int reservation_id) {
        String query = "SELECT reservation_id FROM reservations WHERE reservation_id = " + reservation_id;

        try {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            return rs.next();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static void updateReservation(Connection con,Scanner sc){
        System.out.println("enter the reservation_id of the guest you want to update the detail of : ");
        int reservation_id = sc.nextInt();

        System.out.println("enter the guest name : ");
        String newGuest_name = sc.next();

        System.out.println("enter the contact number : ");
        String newContact_number = sc.next();

        System.out.println("enter the room number : ");
        int newRoom_number = sc.nextInt();

        String query3 = "UPDATE reservations SET guest_name = '" + newGuest_name + "', " +
                "room_number = " + newRoom_number + ", " +
                "contact_number = '" + newContact_number + "' " +
                "WHERE reservation_id = " + reservation_id;

        try{
            Statement stmt4 = con.createStatement();
            int re4 = stmt4.executeUpdate(query3);

            if(re4>0){
                System.out.println("updation successful !!!");
            }else {
                System.out.println("the updation failed !!!");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public static void checkReservation(Connection con, Scanner sc){
        System.out.println("enter the reservation_id of the guest you want to check : ");
        int reservation_id = sc.nextInt();

        String query5 = "select * from reservations where reservation_id = "+reservation_id;

        try{
            Statement stmt5 = con.createStatement();
            ResultSet re5 = stmt5.executeQuery(query5);

            if(re5.next())
            {
                int id = re5.getInt("reservation_id");
                String name = re5.getString("guest_name");
                int room = re5.getInt("room_number");
                String contact = re5.getString("contact_number");
                Timestamp date = re5.getTimestamp("reservation_date");

                System.out.println("RESERVATION ID : " + id);
                System.out.println("GUEST NAME : " + name);
                System.out.println("ROOM NUMBER : " + room);
                System.out.println("CONTACT NUMBER : " + contact);
                System.out.println("RESERVATION DATE : " + date);
            }
            else{
                System.out.println("the reservation id doesnt exist in the database!!!");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }




    }


