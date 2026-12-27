package com.hogar.gerontologico.dao;

import com.hogar.gerontologico.model.Rol;

import java.util.Optional;

public class RolDao extends GenericDao<Rol> {
    public RolDao() {
        super(Rol.class);
    }

    public Optional<Rol> findByNombre(String nombre) {
        return single("SELECT r FROM Rol r WHERE LOWER(r.nombre) = LOWER(:nombre)", "nombre", nombre);
    }
}
