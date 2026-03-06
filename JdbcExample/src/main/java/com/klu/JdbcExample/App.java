package com.klu.JdbcExample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        String url = "jdbc:mysql://localhost:3306/sample";
        String user = "root";
        String password = "root";
        try {
          //Load Driver
          Class.forName("com.mysql.cj.jdbc.Driver");
          //Create connection
          Connection con = DriverManager.getConnection(url, user, password);
          System.out.println("Mysql connected to Jdbc Program");
          Statement stmt = con.createStatement();
          ResultSet rs = stmt.executeQuery("SELECT * FROM student");
          
          while (rs.next()) {
            int srollno = rs.getInt("rollno");
            String sname = rs.getString("name");
            System.out.println(srollno + "" + sname);
          }
          con.close();
        }
        catch(Exception e){
          
        }
    }
}