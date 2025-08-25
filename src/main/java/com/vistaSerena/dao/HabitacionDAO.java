package com.vistaSerena.dao;

import com.vistaSerena.db.DatabaseConnection;
import com.vistaSerena.model.Habitacion;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class HabitacionDAO {

    // INSERT
    public void insertar(Habitacion habitacion) throws SQLException {
        final String sql = "INSERT INTO habitacion (tipo, precio) VALUES (?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, habitacion.getTipo());
            ps.setBigDecimal(2, habitacion.getPrecio());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    habitacion.setId(keys.getLong(1));
                }
            }
        }
    }

    // SELECT * (listar)
    public List<Habitacion> listar() throws SQLException {
        final String sql = "SELECT id, tipo, precio FROM habitacion";
        List<Habitacion> resultado = new ArrayList<>();

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                resultado.add(mapRow(rs));
            }
        }
        return resultado;
    }

    // SELECT by id
    public Optional<Habitacion> buscarPorId(Long id) throws SQLException {
        final String sql = "SELECT id, tipo, precio FROM habitacion WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        }
        return Optional.empty();
    }

    // UPDATE
    public boolean actualizar(Habitacion habitacion) throws SQLException {
        final String sql = "UPDATE habitacion SET tipo = ?, precio = ? WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, habitacion.getTipo());
            ps.setBigDecimal(2, habitacion.getPrecio());
            ps.setLong(3, habitacion.getId());
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean eliminar(Long id) throws SQLException {
        final String sql = "DELETE FROM habitacion WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Helper: mapea una fila del ResultSet a la entidad
    private Habitacion mapRow(ResultSet rs) throws SQLException {
        Habitacion h = new Habitacion();
        h.setId(rs.getLong("id"));
        h.setTipo(rs.getString("tipo"));
        BigDecimal precio = rs.getBigDecimal("precio");
        h.setPrecio(precio != null ? precio : BigDecimal.ZERO);
        return h;
        // Si quieres normalizar precio nulo a 0.00, ya está manejado arriba.
    }
    
}
