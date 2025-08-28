/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package phase3sample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Admin
 */
public class Conexion {
    Connection con;
    
    public Conexion(){
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost/natural_health_and_healing","root","");
        } catch (Exception ex) {
            System.out.println("There were errors while connecting to db");
        }
        
    }
    
    public Connection getConnection(){
        return con;
    }
}
