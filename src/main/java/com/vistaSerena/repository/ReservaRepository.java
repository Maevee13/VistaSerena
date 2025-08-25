package com.vistaSerena.repository;

import com.vistaSerena.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // Buscar por id de habitación
    List<Reserva> findByHabitacion_Id(Long habitacionId);

    // Rango de fechas (por fecha de inicio)
    List<Reserva> findByFechaInicioBetween(LocalDate inicio, LocalDate fin);

    // Intersección de rangos (si quieres detectar choques de reservas)
    List<Reserva> findByHabitacion_IdAndFechaFinGreaterThanEqualAndFechaInicioLessThanEqual(
            Long habitacionId, LocalDate inicio, LocalDate fin);
}
