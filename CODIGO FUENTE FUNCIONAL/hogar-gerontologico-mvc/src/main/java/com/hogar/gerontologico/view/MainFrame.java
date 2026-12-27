package com.hogar.gerontologico.view;

import com.hogar.gerontologico.model.Rol;
import com.hogar.gerontologico.model.Usuario;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;

public class MainFrame extends JFrame {
    public MainFrame(Usuario usuario) {
        setTitle("Sistema de Gestión de Hogares Gerontológicos");
        setSize(1150, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel userLabel = new JLabel(" Usuario: " + usuario.getNombre() + " | Rol: " + usuario.getRol().getNombre());
        add(userLabel, BorderLayout.NORTH);


        
        
        JTabbedPane tabs = new JTabbedPane();

        Rol rol = usuario.getRol();
        String nombreRol = rol.getNombre().toUpperCase();

        if (nombreRol.equals("ADMINISTRADOR")
                || nombreRol.equals("DIRECCION")) {

            tabs.addTab("Hogares", new HogarPanel());
            tabs.addTab("Preinscripción", new PreinscripcionPanel(nombreRol));
            tabs.addTab("Adultos Mayores", new AdultoMayorPanel());

        }
        else if (nombreRol.equals("COORDINACION")) {

            tabs.addTab("Preinscripción", new PreinscripcionPanel(nombreRol));
            tabs.addTab("Adultos Mayores", new AdultoMayorPanel());

        }
        else if (nombreRol.equals("ACUDIENTE")) {

            tabs.addTab("Preinscripción", new PreinscripcionPanel(nombreRol));

        }        
        /*  
        tabs.addTab("Hogares", new HogarPanel());
        tabs.addTab("Preinscripciones", new PreinscripcionPanel());
        tabs.addTab("Adultos mayores", new AdultoMayorPanel());
        */

        add(tabs, BorderLayout.CENTER);
    }
}
