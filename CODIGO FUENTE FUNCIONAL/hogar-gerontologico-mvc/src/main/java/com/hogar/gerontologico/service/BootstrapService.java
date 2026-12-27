package com.hogar.gerontologico.service;

import com.hogar.gerontologico.dao.RolDao;
import com.hogar.gerontologico.dao.UsuarioDao;
import com.hogar.gerontologico.model.Rol;
import com.hogar.gerontologico.model.Usuario;
import com.hogar.gerontologico.util.PasswordUtil;

public class BootstrapService {
    private final RolDao rolDao = new RolDao();
    private final UsuarioDao usuarioDao = new UsuarioDao();

    public void initialize() {
        Rol adminRol = ensureRol("ADMINISTRADOR");
        ensureRol("DIRECCION");
        ensureRol("COORDINACION");
        ensureRol("ACUDIENTE");

        usuarioDao.findByCorreo("admin@hogar.local").orElseGet(() ->
                usuarioDao.save(new Usuario(
                        "Administrador del sistema",
                        "admin@hogar.local",
                        PasswordUtil.hash("Admin1234"),
                        adminRol
                ))
        );
    }

    private Rol ensureRol(String nombre) {
        return rolDao.findByNombre(nombre).orElseGet(() -> rolDao.save(new Rol(nombre)));
    }
}
