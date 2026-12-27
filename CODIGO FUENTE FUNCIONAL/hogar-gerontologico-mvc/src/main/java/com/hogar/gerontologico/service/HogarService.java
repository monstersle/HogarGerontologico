package com.hogar.gerontologico.service;

import com.hogar.gerontologico.dao.HabitacionDao;
import com.hogar.gerontologico.dao.HogarDao;
import com.hogar.gerontologico.model.CategoriaServicio;
import com.hogar.gerontologico.model.Habitacion;
import com.hogar.gerontologico.model.HogarGerontologico;
import com.hogar.gerontologico.util.ValidationUtil;

import java.util.List;

public class HogarService {
    private final HogarDao hogarDao = new HogarDao();
    private final HabitacionDao habitacionDao = new HabitacionDao();

    public HogarGerontologico crearHogar(String nombre, String direccion, int capacidad, String telefono) {
        ValidationUtil.requireText(nombre, "nombre del hogar");
        ValidationUtil.requireText(direccion, "dirección");
        ValidationUtil.requirePositive(capacidad, "capacidad");
        return hogarDao.save(new HogarGerontologico(nombre, direccion, capacidad, telefono));
    }

    public Habitacion crearHabitacion(Long hogarId, String numero, CategoriaServicio tipo, int capacidad) {
        ValidationUtil.requireText(numero, "número de habitación");
        ValidationUtil.requirePositive(capacidad, "capacidad de habitación");
        HogarGerontologico hogar = hogarDao.findById(hogarId)
                .orElseThrow(() -> new IllegalArgumentException("Hogar no encontrado."));
        Habitacion habitacion = new Habitacion(numero, tipo, capacidad, hogar);
        return habitacionDao.save(habitacion);
    }

    public List<HogarGerontologico> listarHogaresActivos() {
        return hogarDao.findActivos();
    }

    public List<Habitacion> listarHabitaciones(Long hogarId) {
        return habitacionDao.findByHogar(hogarId);
    }

    public List<Habitacion> listarHabitacionesDisponibles(CategoriaServicio categoria) {
        return habitacionDao.findDisponibles(categoria);
    }
}
