package com.hogar.gerontologico.controller;

import com.hogar.gerontologico.model.CategoriaServicio;
import com.hogar.gerontologico.model.Habitacion;
import com.hogar.gerontologico.model.HogarGerontologico;
import com.hogar.gerontologico.service.HogarService;

import java.util.List;

public class HogarController {
    private final HogarService hogarService = new HogarService();

    public HogarGerontologico crearHogar(String nombre, String direccion, int capacidad, String telefono) {
        return hogarService.crearHogar(nombre, direccion, capacidad, telefono);
    }

    public Habitacion crearHabitacion(Long hogarId, String numero, CategoriaServicio tipo, int capacidad) {
        return hogarService.crearHabitacion(hogarId, numero, tipo, capacidad);
    }

    public List<HogarGerontologico> listarHogares() {
        return hogarService.listarHogaresActivos();
    }

    public List<Habitacion> listarHabitaciones(Long hogarId) {
        return hogarService.listarHabitaciones(hogarId);
    }

    public List<Habitacion> listarHabitacionesDisponibles(CategoriaServicio categoria) {
        return hogarService.listarHabitacionesDisponibles(categoria);
    }
}
