package com.hogar.gerontologico.model;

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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "habitacion")
public class Habitacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_habitacion")
    private Long id;

    @Column(nullable = false, length = 30)
    private String numero;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private CategoriaServicio tipo;

    @Column(nullable = false)
    private int capacidad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EstadoHabitacion estado = EstadoHabitacion.DISPONIBLE;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_hogar", nullable = false)
    private HogarGerontologico hogar;

    @OneToMany(mappedBy = "habitacion", fetch = FetchType.LAZY)
    private List<AdultoMayor> ocupantes = new ArrayList<>();

    public Habitacion() {
    }

    public Habitacion(String numero, CategoriaServicio tipo, int capacidad, HogarGerontologico hogar) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.hogar = hogar;
    }

    public int obtenerOcupacionActual() {
        return (int) ocupantes.stream()
                .filter(adulto -> adulto.getEstado() == EstadoAdulto.ACTIVO)
                .count();
    }

    public boolean tieneDisponibilidad() {
        return estado != EstadoHabitacion.INHABILITADA && obtenerOcupacionActual() < capacidad;
    }

    public void actualizarEstadoPorOcupacion() {
        if (estado == EstadoHabitacion.INHABILITADA) {
            return;
        }
        estado = obtenerOcupacionActual() >= capacidad ? EstadoHabitacion.LLENA : EstadoHabitacion.DISPONIBLE;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public CategoriaServicio getTipo() { return tipo; }
    public void setTipo(CategoriaServicio tipo) { this.tipo = tipo; }
    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public EstadoHabitacion getEstado() { return estado; }
    public void setEstado(EstadoHabitacion estado) { this.estado = estado; }
    public HogarGerontologico getHogar() { return hogar; }
    public void setHogar(HogarGerontologico hogar) { this.hogar = hogar; }
    public List<AdultoMayor> getOcupantes() { return ocupantes; }
    public void setOcupantes(List<AdultoMayor> ocupantes) { this.ocupantes = ocupantes; }

    @Override
    public String toString() {
        String hogarNombre = hogar == null ? "Sin hogar" : hogar.getNombre();
        return hogarNombre + " - Hab. " + numero + " (" + tipo + ")";
    }
}
