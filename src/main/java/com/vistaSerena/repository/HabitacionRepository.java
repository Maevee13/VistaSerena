package com.vistaSerena.repository;

import com.vistaSerena.model.Habitacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HabitacionRepository extends JpaRepository<Habitacion, Long> {

    // Ejemplos de métodos derivados por convención:
    List<Habitacion> findByTipo(String tipo);

    // Si luego quieres buscar por rango de precio:
    // List<Habitacion> findByPrecioBetween(BigDecimal min, BigDecimal max);
}