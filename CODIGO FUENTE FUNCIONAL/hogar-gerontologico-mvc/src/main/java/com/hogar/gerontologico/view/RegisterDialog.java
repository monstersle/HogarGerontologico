package com.hogar.gerontologico.view;

import com.hogar.gerontologico.controller.AuthController;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class RegisterDialog extends JDialog {
    private final AuthController authController = new AuthController();
    private final JTextField nombreField = new JTextField(24);
    private final JTextField correoField = new JTextField(24);
    private final JPasswordField passwordField = new JPasswordField(24);
    private final JComboBox<String> rolCombo = new JComboBox<>(new String[]{"ACUDIENTE", "COORDINACION", "DIRECCION"});

    public RegisterDialog(LoginFrame parent) {
        super(parent, "Registro de usuario", true);
        setSize(430, 260);
        setLocationRelativeTo(parent);
        add(buildForm());
    }

    private JPanel buildForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addRow(panel, gbc, 0, "Nombre:", nombreField);
        addRow(panel, gbc, 1, "Correo:", correoField);
        addRow(panel, gbc, 2, "Contraseña:", passwordField);
        addRow(panel, gbc, 3, "Rol:", rolCombo);

        JButton saveButton = new JButton("Crear usuario");
        saveButton.addActionListener(e -> save());
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(saveButton, gbc);
        return panel;
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component component) {
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(component, gbc);
    }

    private void save() {
        try {
            authController.registrar(nombreField.getText(), correoField.getText(), new String(passwordField.getPassword()),
                    (String) rolCombo.getSelectedItem());
            DialogUtil.info(this, "Usuario creado correctamente.");
            dispose();
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }
}
