package com.ucompensar.patronesdiseno.losatuendos.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {
    private Connection con;

    public PersonaDAO(Connection con) {
        this.con = con;
    }

    // Crear una nueva persona
    public void crearPersona(int id, String nombre, String direccion, String telefono, String email, 
                             String fechaNacimiento, String nacionalidad) {
        String sql = "INSERT INTO Persona (id, nombre, direccion, telefono, email, fechaNacimiento, nacionalidad) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setString(3, direccion);
            ps.setString(4, telefono);
            ps.setString(5, email);
            ps.setString(6, fechaNacimiento);
            ps.setString(7, nacionalidad);
            ps.executeUpdate();
            System.out.println("Persona creada exitosamente.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Leer todas las personas
    public List<String> leerPersonas() {
        List<String> personas = new ArrayList<>();
        String sql = "SELECT * FROM Persona";
        try (PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String persona = "ID: " + rs.getInt("id") + ", Nombre: " + rs.getString("nombre") +
                        ", Dirección: " + rs.getString("direccion") + ", Teléfono: " + rs.getString("telefono");
                personas.add(persona);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return personas;
    }

    // Actualizar una persona por ID
    public void actualizarPersona(int id, String nombre) {
        String sql = "UPDATE Persona SET nombre = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Persona actualizada exitosamente.");
            } else {
                System.out.println("No se encontró una persona con el ID proporcionado.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Eliminar una persona por ID
    public void eliminarPersona(int id) {
        String sql = "DELETE FROM Persona WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Persona eliminada exitosamente.");
            } else {
                System.out.println("No se encontró una persona con el ID proporcionado.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
