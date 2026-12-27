package com.hogar.gerontologico.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "visita_diagnostica")
public class VisitaDiagnostica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_visita")
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    @Column(columnDefinition = "TEXT")
    private String observaciones;

    @Column(columnDefinition = "TEXT")
    private String resultados;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_preinscripcion", nullable = false, unique = true)
    private Preinscripcion preinscripcion;

    public VisitaDiagnostica() {
    }

    public VisitaDiagnostica(LocalDate fecha, LocalTime hora, String observaciones, Preinscripcion preinscripcion) {
        this.fecha = fecha;
        this.hora = hora;
        this.observaciones = observaciones;
        this.preinscripcion = preinscripcion;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    public String getResultados() { return resultados; }
    public void setResultados(String resultados) { this.resultados = resultados; }
    public Preinscripcion getPreinscripcion() { return preinscripcion; }
    public void setPreinscripcion(Preinscripcion preinscripcion) { this.preinscripcion = preinscripcion; }
}
