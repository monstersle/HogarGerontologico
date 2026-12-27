package com.hogar.gerontologico.view;

import com.hogar.gerontologico.controller.AuthController;
import com.hogar.gerontologico.model.Usuario;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class LoginFrame extends JFrame {
    private final AuthController authController = new AuthController();
    private final JTextField correoField = new JTextField(24);
    private final JPasswordField passwordField = new JPasswordField(24);

    public LoginFrame() {
        setTitle("Sistema de Gestión - Hogares Gerontológicos");
        setSize(560, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        JLabel title = new JLabel("GERONTOLOGICO LA BUENA VIDA", JLabel.CENTER);
        title.setFont(title.getFont().deriveFont(20f));
        add(title, BorderLayout.NORTH);
        add(buildForm(), BorderLayout.CENTER);
    }

    private JPanel buildForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Correo:"), gbc);
        gbc.gridx = 1;
        panel.add(correoField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Contraseña:"), gbc);
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        JButton loginButton = new JButton("Iniciar sesión");
        loginButton.addActionListener(e -> login());
        JButton registerButton = new JButton("Registrarse");
        registerButton.addActionListener(e -> new RegisterDialog(this).setVisible(true));

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(registerButton, gbc);
        gbc.gridx = 1;
        panel.add(loginButton, gbc);

        JLabel help = new JLabel("Usuario inicial: admin@hogar.local / Admin1234", JLabel.CENTER);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(help, gbc);
        return panel;
    }

    private void login() {
        try {
            Usuario usuario = authController.login(correoField.getText(), new String(passwordField.getPassword()));
            new MainFrame(usuario).setVisible(true);
            dispose();
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }
}
