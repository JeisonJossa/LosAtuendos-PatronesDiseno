package com.ucompensar.patronesdiseno.losatuendos.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CRUDTest {
    public static void main(String[] args) {
        // URL de conexión
        String connectionUrl = "jdbc:sqlserver://localhost:1433;databaseName=AlquilerVestuario;user=sa;password=" + System.getenv("DB_PASSWORD") + ";encrypt=false;";
        
        // Establecer la conexión
        try (Connection con = DriverManager.getConnection(connectionUrl)) {
            PersonaDAO personaDAO = new PersonaDAO(con);

            // Crear persona
            personaDAO.crearPersona(6, "Pedro Sanchez", "Calle Nueva 123", "555123456", "pedro@mail.com", "1988-05-05", "Colombiana");

            // Leer personas
            System.out.println("Lista de personas:");
            for (String persona : personaDAO.leerPersonas()) {
                System.out.println(persona);
            }

            // Actualizar persona
            personaDAO.actualizarPersona(6, "Pedro Santos");

            // Eliminar persona
            personaDAO.eliminarPersona(6);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
