package com.hogar.gerontologico.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "preinscripcion")
public class Preinscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_preinscripcion")
    private Long id;

    @Column(nullable = false)
    private LocalDate fecha = LocalDate.now();

    @Enumerated(EnumType.STRING)
    @Column(name = "categoria_solicitada", nullable = false, length = 30)
    private CategoriaServicio categoriaSolicitada;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EstadoSolicitud estado = EstadoSolicitud.PENDIENTE;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_acudiente", nullable = false)
    private Acudiente acudiente;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "id_adulto", nullable = false)
    private AdultoMayor adulto;

    @OneToOne(mappedBy = "preinscripcion", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private Entrevista entrevista;

    @OneToOne(mappedBy = "preinscripcion", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private VisitaDiagnostica visitaDiagnostica;

    public Preinscripcion() {
    }

    public Preinscripcion(Acudiente acudiente, AdultoMayor adulto, CategoriaServicio categoriaSolicitada) {
        this.acudiente = acudiente;
        this.adulto = adulto;
        this.categoriaSolicitada = categoriaSolicitada;
    }

    public void aprobar() {
        this.estado = EstadoSolicitud.APROBADA;
    }

    public void rechazar() {
        this.estado = EstadoSolicitud.RECHAZADA;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public CategoriaServicio getCategoriaSolicitada() { return categoriaSolicitada; }
    public void setCategoriaSolicitada(CategoriaServicio categoriaSolicitada) { this.categoriaSolicitada = categoriaSolicitada; }
    public EstadoSolicitud getEstado() { return estado; }
    public void setEstado(EstadoSolicitud estado) { this.estado = estado; }
    public Acudiente getAcudiente() { return acudiente; }
    public void setAcudiente(Acudiente acudiente) { this.acudiente = acudiente; }
    public AdultoMayor getAdulto() { return adulto; }
    public void setAdulto(AdultoMayor adulto) { this.adulto = adulto; }
    public Entrevista getEntrevista() { return entrevista; }
    public void setEntrevista(Entrevista entrevista) { this.entrevista = entrevista; }
    public VisitaDiagnostica getVisitaDiagnostica() { return visitaDiagnostica; }
    public void setVisitaDiagnostica(VisitaDiagnostica visitaDiagnostica) { this.visitaDiagnostica = visitaDiagnostica; }
}
