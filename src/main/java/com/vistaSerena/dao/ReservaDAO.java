package com.vistaSerena.dao;

import com.vistaSerena.db.DatabaseConnection;
import com.vistaSerena.model.Habitacion;
import com.vistaSerena.model.Reserva;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReservaDAO {

      // INSERT
    public void insertar(Reserva r) throws SQLException {
        final String sql = "INSERT INTO reserva (fecha_inicio, fecha_fin, habitacion_id) VALUES (?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, Date.valueOf(r.getFechaInicio()));
            ps.setDate(2, Date.valueOf(r.getFechaFin()));
            ps.setLong(3, r.getHabitacion().getId());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) r.setId(keys.getLong(1));
            }
        }
    }

    // SELECT * (listar)
    public List<Reserva> listar() throws SQLException {
        final String sql = "SELECT id, fecha_inicio, fecha_fin, habitacion_id FROM reserva";
        List<Reserva> out = new ArrayList<>();

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) out.add(mapRow(rs));
        }
        return out;
    }

    // SELECT by id
    public Optional<Reserva> buscarPorId(Long id) throws SQLException {
        final String sql = "SELECT id, fecha_inicio, fecha_fin, habitacion_id FROM reserva WHERE id = ?";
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
    public boolean actualizar(Reserva r) throws SQLException {
        final String sql = "UPDATE reserva SET fecha_inicio = ?, fecha_fin = ?, habitacion_id = ? WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(r.getFechaInicio()));
            ps.setDate(2, Date.valueOf(r.getFechaFin()));
            ps.setLong(3, r.getHabitacion().getId());
            ps.setLong(4, r.getId());
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    public boolean eliminar(Long id) throws SQLException {
        final String sql = "DELETE FROM reserva WHERE id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Helper: mapeo de fila a entidad (hidrata Habitacion solo con id para rendimiento)
    private Reserva mapRow(ResultSet rs) throws SQLException {
        Reserva r = new Reserva();
        r.setId(rs.getLong("id"));
        Date fi = rs.getDate("fecha_inicio");
        Date ff = rs.getDate("fecha_fin");
        r.setFechaInicio(fi != null ? fi.toLocalDate() : null);
        r.setFechaFin(ff != null ? ff.toLocalDate() : null);

        Habitacion h = new Habitacion();
        h.setId(rs.getLong("habitacion_id")); // si luego quieres traer tipo/precio, haz JOIN o usa HabitacionDAO
        r.setHabitacion(h);

        return r;
    }
    
}
