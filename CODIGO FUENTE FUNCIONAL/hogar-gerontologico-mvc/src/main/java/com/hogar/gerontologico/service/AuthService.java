package com.hogar.gerontologico.service;

import com.hogar.gerontologico.dao.RolDao;
import com.hogar.gerontologico.dao.UsuarioDao;
import com.hogar.gerontologico.model.Rol;
import com.hogar.gerontologico.model.Usuario;
import com.hogar.gerontologico.util.PasswordUtil;
import com.hogar.gerontologico.util.ValidationUtil;

public class AuthService {
    private final UsuarioDao usuarioDao = new UsuarioDao();
    private final RolDao rolDao = new RolDao();

    public Usuario login(String correo, String contrasena) {
        ValidationUtil.requireEmail(correo);
        ValidationUtil.requireText(contrasena, "contraseña");
        Usuario usuario = usuarioDao.findByCorreo(correo)
                .orElseThrow(() -> new IllegalArgumentException("Usuario o contraseña incorrectos."));
        if (!usuario.isActivo() || !PasswordUtil.verify(contrasena, usuario.getContrasena())) {
            throw new IllegalArgumentException("Usuario o contraseña incorrectos.");
        }
        return usuario;
    }

    public Usuario registrar(String nombre, String correo, String contrasena, String rolNombre) {
        ValidationUtil.requireText(nombre, "nombre");
        ValidationUtil.requireEmail(correo);
        ValidationUtil.requireText(contrasena, "contraseña");
        if (usuarioDao.findByCorreo(correo).isPresent()) {
            throw new IllegalArgumentException("Ya existe un usuario registrado con ese correo.");
        }
        Rol rol = rolDao.findByNombre(rolNombre)
                .orElseThrow(() -> new IllegalArgumentException("El rol indicado no existe."));
        Usuario usuario = new Usuario(nombre, correo, PasswordUtil.hash(contrasena), rol);
        return usuarioDao.save(usuario);
    }
}
