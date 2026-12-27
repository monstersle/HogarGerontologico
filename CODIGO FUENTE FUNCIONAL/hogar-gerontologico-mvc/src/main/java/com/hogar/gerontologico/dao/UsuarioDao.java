package com.hogar.gerontologico.dao;

import com.hogar.gerontologico.model.Usuario;

import java.util.Optional;

public class UsuarioDao extends GenericDao<Usuario> {
    public UsuarioDao() {
        super(Usuario.class);
    }

    public Optional<Usuario> findByCorreo(String correo) {
        return single("SELECT u FROM Usuario u JOIN FETCH u.rol WHERE LOWER(u.correo) = LOWER(:correo)", "correo", correo);
    }
}
