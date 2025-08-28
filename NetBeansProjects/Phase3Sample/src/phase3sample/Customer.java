/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package phase3sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class Customer {
     
    //Create a function to connect with mysql database
      public static Connection getConnection(){
       
       Connection con = null;
       
        try {
            Class.forName("com.mysql.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/naturalhealthandhealing","root","");
        }catch(ClassNotFoundException e) {
            System.out.println("ClassNotFoundException" + e);
        }
        catch (SQLException ex) {
            System.out.println("SQLException" + ex);
        }
       
       return con;   
   }         
    
}
