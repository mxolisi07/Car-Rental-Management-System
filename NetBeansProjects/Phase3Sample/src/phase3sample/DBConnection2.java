/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package phase3sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class DBConnection2 {
    
    public static Connection connectDB(){
        Connection con = null;
        try{
            //register jdbc,  not required for newer versions of jdk
            Class.forName("com.mysql.cj.jdbc.Driver");
            //open a connection
            con = DriverManager.getConnection("jdbc:mysql://localhost/natural_health_and_healing","root","");
            return con;
        }
        catch(ClassNotFoundException | SQLException ex){
            System.out.println("There were errors while connecting to db");
            ex.printStackTrace();
            //return null;
        }
        finally{
            return con;
        }
    }
    
}
