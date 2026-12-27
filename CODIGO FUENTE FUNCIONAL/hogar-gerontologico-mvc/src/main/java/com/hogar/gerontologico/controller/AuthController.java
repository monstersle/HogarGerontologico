package com.hogar.gerontologico.controller;

import com.hogar.gerontologico.model.Usuario;
import com.hogar.gerontologico.service.AuthService;

public class AuthController {
    private final AuthService authService = new AuthService();

    public Usuario login(String correo, String contrasena) {
        return authService.login(correo, contrasena);
    }

    public Usuario registrar(String nombre, String correo, String contrasena, String rol) {
        return authService.registrar(nombre, correo, contrasena, rol);
    }
}
