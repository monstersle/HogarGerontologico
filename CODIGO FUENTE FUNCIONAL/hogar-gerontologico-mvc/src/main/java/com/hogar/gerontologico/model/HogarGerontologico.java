package com.hogar.gerontologico.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "hogar_gerontologico")
public class HogarGerontologico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_hogar")
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 180)
    private String direccion;

    @Column(nullable = false)
    private int capacidad;

    @Column(length = 30)
    private String telefono;

    @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "hogar", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Habitacion> habitaciones = new ArrayList<>();

    public HogarGerontologico() {
    }

    public HogarGerontologico(String nombre, String direccion, int capacidad, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.capacidad = capacidad;
        this.telefono = telefono;
    }

    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
        habitacion.setHogar(this);
    }

    public int obtenerOcupacionTotal() {
        return habitaciones.stream().mapToInt(Habitacion::obtenerOcupacionActual).sum();
    }

    public void desactivar() {
        this.activo = false;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public List<Habitacion> getHabitaciones() { return habitaciones; }
    public void setHabitaciones(List<Habitacion> habitaciones) { this.habitaciones = habitaciones; }

    @Override
    public String toString() {
        return nombre;
    }
}
