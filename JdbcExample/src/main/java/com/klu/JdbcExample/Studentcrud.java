package com.klu.JdbcExample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Studentcrud {

    String url = "jdbc:mysql://localhost:3306/sample";
    String user = "root";
    String password = "root";

    public static void main(String[] args) {

        Studentcrud sc = new Studentcrud();

        try {
            // Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(
                    sc.url, sc.user, sc.password);

            System.out.println("Mysql connected to Jdbc Program");

            Statement stmt = con.createStatement();

            //stmt.executeUpdate("insert into student values(5,'anu')");
            //System.out.println("record inserted");
//update record 
            //stmt.executeUpdate("UPDATE student SET name = 'kenny' WHERE rollno = 1");
            //System.out.println("Record Updated");
            
          //delete record
            stmt.executeUpdate("DELETE FROM student WHERE rollno = 2");
            System.out.println("Record Updated");
           
            ResultSet rs = stmt.executeQuery("SELECT * FROM student");

            while (rs.next()) {
                int srollno = rs.getInt("rollno");
                String sname = rs.getString("name");
                System.out.println(srollno + " " + sname);
            }
            con.close();

        } catch (Exception e) {
        
        }
    }
}