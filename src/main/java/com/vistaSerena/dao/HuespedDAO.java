package com.vistaSerena.dao;

import com.vistaSerena.db.DatabaseConnection;
import com.vistaSerena.model.Huesped;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HuespedDAO {

  // Insertar datos
    public void insertar(Huesped h) throws SQLException {
        String sql = "INSERT INTO huesped (nombre, apellido, email) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, h.getNombre());
            stmt.setString(2, h.getApellido());
            stmt.setString(3, h.getEmail());
            stmt.executeUpdate();
        }
    }

    // Consultar todos los huespedes
    public List<Huesped> consultarTodos() throws SQLException {
        List<Huesped> lista = new ArrayList<>();
        String sql = "SELECT * FROM huesped";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Huesped h = new Huesped();
                h.setId(rs.getInt("id"));
                h.setNombre(rs.getString("nombre"));
                h.setApellido(rs.getString("apellido"));
                h.setEmail(rs.getString("email"));
                lista.add(h);
            }
        }
        return lista;
    }

    // Actualizar datos
    public void actualizar(Huesped h) throws SQLException {
        String sql = "UPDATE huesped SET nombre=?, apellido=?, email=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, h.getNombre());
            stmt.setString(2, h.getApellido());
            stmt.setString(3, h.getEmail());
            stmt.setInt(4, h.getId());
            stmt.executeUpdate();
        }
    }

    // Eliminar datos
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM huesped WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }  
    
}
