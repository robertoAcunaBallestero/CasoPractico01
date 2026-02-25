package com.example.domain;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class Sala implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    @NotBlank(message = "El nombre es obligatorio.")
    private String nombre;

    @Min(value = 1, message = "La capacidad debe ser mayor a 0.")
    private int capacidad;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
}
