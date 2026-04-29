package prac;

import java.sql.*;


public class Main {
    static void main() throws ClassNotFoundException{

        String url = "jdbc:mysql://localhost:3306/students";
        String password ="";
        String username = "root";
        String query = "select * from users;";
        //String query1 = "insert into users(id, name) values (8, 'anish');";
        //String query2 = "delete from users where id = 5;";
        String query3 = "update users set name = 'anish pun' where id = 7;";
        //1st step is to load the drivers
        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("driver loaded sucessfully");

        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        try{
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("connection created sucessfully");

          /*  Statement stmt1 = con.createStatement();
            int re1 = stmt1.executeUpdate(query1);

            if(re1>0) {
                System.out.println("rows upadted !!" + re1 + "row(s) were affected");
            }else{
                System.out.println("insertion failed ");
            }

        */


        /*
            //this is for deletion of the record form the database
            Statement stmt2 = con.createStatement();
            int re2 = stmt2.executeUpdate(query2);

            if(re2>0){
                System.out.println("rows deleted !!" +re2+" row(s) were affected!!");
            }else{
                System.out.println("deletion failed");
            }
        */

        //this one is for updating the value in the database
            Statement stmt3 = con.createStatement();
            int re3 = stmt3.executeUpdate(query3);

            if(re3>0){
                System.out.println("rows updated !!" +re3+" row(s) were affected!!");
            }else{
                System.out.println("updated failed");
            }




            Statement stmt = con.createStatement();
            ResultSet re = stmt.executeQuery(query);

            while(re.next()){
                int id = re.getInt("id");
                String name = re.getString("name");
                System.out.println("id is : "+id);
                System.out.println("name is : "+ name);
            }



            stmt.close();
            stmt3.close();
            con.close();
            System.out.println("connection closed sucessfully");

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }
}


