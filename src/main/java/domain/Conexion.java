package domain;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public Connection getConexion() {
        Connection conexion = null;
        try{
            conexion = DriverManager.getConnection("jdbc:mysql://localhost:3306/twitter", "root", "12345");
            if (conexion != null){
                System.out.println("CONEXION EXITOSA");
            }
        }catch(Exception e){
            System.out.println("EROR AL ESTABLECER CONEXION");
        }
        return conexion;
    }
}
