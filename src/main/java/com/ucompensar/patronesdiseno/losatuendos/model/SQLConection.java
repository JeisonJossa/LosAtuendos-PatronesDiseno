package com.ucompensar.patronesdiseno.losatuendos.model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLConection {
	 public static void main(String[] args) {
	        // URL de conexión
		 	String connectionUrl = "jdbc:sqlserver://localhost:1433;databaseName=AlquilerVestuario;user=sa;password=" + System.getenv("DB_PASSWORD") + ";encrypt=false;";

	        
	        // Establecer la conexión
	        try (Connection con = DriverManager.getConnection(connectionUrl)) {
	            if (con != null) {
	                System.out.println("Conexión exitosa a SQL Server.");
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
}



