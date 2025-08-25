package com.vistaSerena.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "habitacion")

public class Habitacion {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 30)
    private String tipo;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    public Habitacion() {}

    public Habitacion(String tipo, BigDecimal precio) {
        this.tipo = tipo;
        this.precio = precio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }

}

