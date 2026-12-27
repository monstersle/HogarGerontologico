package com.hogar.gerontologico;

import com.hogar.gerontologico.service.BootstrapService;
import com.hogar.gerontologico.view.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Hogar_Gerontologico {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                new BootstrapService().initialize();
                new LoginFrame().setVisible(true);
            } catch (Exception ex) {
                ex.printStackTrace();
                javax.swing.JOptionPane.showMessageDialog(null,
                        "No se pudo iniciar el sistema: " + ex.getMessage(),
                        "Error de inicio",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
