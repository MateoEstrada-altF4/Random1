package DAO;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;



public class Conexion {
    
  
    private static String User = "root";
    private static String Password = "123456789";

    private static String Url = "jdbc:mysql://localhost:3306/tienda";
    
    
    public Connection getConnection(){
        Connection conx= null; 
        try{
            
            conx=(Connection)DriverManager.getConnection(Url,User,Password);
            System.out.println("\u001b[32mHola Mateo, tu Conexion esta establecida :) ");
        }catch(SQLException e){
    
            System.out.println("Error en la conexion ");
        }
        return conx;
    }
}