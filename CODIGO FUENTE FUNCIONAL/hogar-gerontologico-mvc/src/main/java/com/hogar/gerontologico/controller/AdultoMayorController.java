package com.hogar.gerontologico.controller;

import com.hogar.gerontologico.model.AdultoMayor;
import com.hogar.gerontologico.service.AdultoMayorService;

import java.util.List;

public class AdultoMayorController {
    private final AdultoMayorService service = new AdultoMayorService();

    public List<AdultoMayor> listarActivos() {
        return service.listarActivos();
    }

    public List<AdultoMayor> buscar(String texto) {
        return service.buscar(texto);
    }
}
