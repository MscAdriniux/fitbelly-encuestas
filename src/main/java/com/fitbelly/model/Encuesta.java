package com.fitbelly.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "encuestas_satisfaccion")
public class Encuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "puntuacion_calidad", nullable = false)
    private Integer puntuacionCalidad;

    @Column(name = "puntuacion_servicio", nullable = false)
    private Integer puntuacionServicio;

    @Column(name = "puntuacion_ambiente", nullable = false)
    private Integer puntuacionAmbiente;

    @Column(name = "comentarios", length = 1000)
    private String comentarios;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;

    @PrePersist
    protected void onCreate() {
        this.fechaCreacion = LocalDateTime.now();
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getPuntuacionCalidad() { return puntuacionCalidad; }
    public void setPuntuacionCalidad(Integer calidad) { this.puntuacionCalidad = calidad; }

    public Integer getPuntuacionServicio() { return puntuacionServicio; }
    public void setPuntuacionServicio(Integer servicio) { this.puntuacionServicio = servicio; }

    public Integer getPuntuacionAmbiente() { return puntuacionAmbiente; }
    public void setPuntuacionAmbiente(Integer ambiente) { this.puntuacionAmbiente = ambiente; }

    public String getComentarios() { return comentarios; }
    public void setComentarios(String comentarios) { this.comentarios = comentarios; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}