package com.hogar.gerontologico.controller;

import com.hogar.gerontologico.model.CategoriaServicio;
import com.hogar.gerontologico.model.Preinscripcion;
import com.hogar.gerontologico.service.PreinscripcionService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PreinscripcionController {
    private final PreinscripcionService service = new PreinscripcionService();

    public Preinscripcion registrar(String nombreAcudiente,
                                    String correoAcudiente,
                                    String telefono,
                                    String direccion,
                                    String nombreAdulto,
                                    String documentoAdulto,
                                    LocalDate fechaNacimiento,
                                    CategoriaServicio categoria) {
        return service.registrarPreinscripcion(nombreAcudiente, correoAcudiente, telefono, direccion,
                nombreAdulto, documentoAdulto, fechaNacimiento, categoria);
    }

    public void programarEntrevista(Long id, LocalDate fecha, LocalTime hora, String observaciones) {
        service.programarEntrevista(id, fecha, hora, observaciones);
    }

    public void programarVisita(Long id, LocalDate fecha, LocalTime hora, String observaciones) {
        service.programarVisitaDiagnostica(id, fecha, hora, observaciones);
    }

    public void aprobarYAsignar(Long id, Long habitacionId) {
        service.aprobarYAsignar(id, habitacionId);
    }

    public void rechazar(Long id) {
        service.rechazar(id);
    }

    public List<Preinscripcion> listar() {
        return service.listar();
    }
}
