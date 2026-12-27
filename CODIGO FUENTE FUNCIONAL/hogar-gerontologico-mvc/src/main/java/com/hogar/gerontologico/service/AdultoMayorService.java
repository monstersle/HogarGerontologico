package com.hogar.gerontologico.service;

import com.hogar.gerontologico.dao.AdultoMayorDao;
import com.hogar.gerontologico.model.AdultoMayor;
import com.hogar.gerontologico.model.EstadoAdulto;

import java.util.List;

public class AdultoMayorService {
    private final AdultoMayorDao adultoMayorDao = new AdultoMayorDao();

    public List<AdultoMayor> listarActivos() {
        return adultoMayorDao.findByEstado(EstadoAdulto.ACTIVO);
    }

    public List<AdultoMayor> buscar(String texto) {
        if (texto == null || texto.isBlank()) {
            return adultoMayorDao.findAll();
        }
        return adultoMayorDao.search(texto);
    }
}
