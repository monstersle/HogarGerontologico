package com.hogar.gerontologico.view;

import com.hogar.gerontologico.controller.HogarController;
import com.hogar.gerontologico.model.CategoriaServicio;
import com.hogar.gerontologico.model.Habitacion;
import com.hogar.gerontologico.model.HogarGerontologico;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.util.List;

public class HogarPanel extends JPanel {
    private final HogarController controller = new HogarController();
    private final JTextField nombreField = new JTextField(18);
    private final JTextField direccionField = new JTextField(18);
    private final JTextField capacidadField = new JTextField(8);
    private final JTextField telefonoField = new JTextField(12);
    private final JComboBox<HogarGerontologico> hogarCombo = new JComboBox<>();
    private final JTextField numeroHabField = new JTextField(8);
    private final JTextField capacidadHabField = new JTextField(8);
    private final JComboBox<CategoriaServicio> tipoHabCombo = new JComboBox<>(CategoriaServicio.values());
    private final DefaultTableModel hogarModel = new DefaultTableModel(new String[]{"ID", "Nombre", "Dirección", "Capacidad", "Ocupación"}, 0);
    private final DefaultTableModel habitacionModel = new DefaultTableModel(new String[]{"ID", "Número", "Tipo", "Capacidad", "Ocupación", "Estado"}, 0);

    public HogarPanel() {
        setLayout(new BorderLayout(10, 10));
        add(buildForms(), BorderLayout.NORTH);
        add(buildTables(), BorderLayout.CENTER);
        refreshAll();
    }

    private JPanel buildForms() {
        JPanel wrapper = new JPanel(new GridLayout(1, 2, 12, 12));
        wrapper.add(buildHogarForm());
        wrapper.add(buildHabitacionForm());
        return wrapper;
    }

    private JPanel buildHogarForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(javax.swing.BorderFactory.createTitledBorder("Crear hogar gerontológico"));
        GridBagConstraints gbc = constraints();
        addRow(panel, gbc, 0, "Nombre", nombreField);
        addRow(panel, gbc, 1, "Dirección", direccionField);
        addRow(panel, gbc, 2, "Capacidad", capacidadField);
        addRow(panel, gbc, 3, "Teléfono", telefonoField);
        JButton saveButton = new JButton("Guardar hogar");
        saveButton.addActionListener(e -> saveHogar());
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(saveButton, gbc);
        return panel;
    }

    private JPanel buildHabitacionForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(javax.swing.BorderFactory.createTitledBorder("Crear habitación"));
        GridBagConstraints gbc = constraints();
        addRow(panel, gbc, 0, "Hogar", hogarCombo);
        addRow(panel, gbc, 1, "Número", numeroHabField);
        addRow(panel, gbc, 2, "Tipo", tipoHabCombo);
        addRow(panel, gbc, 3, "Capacidad", capacidadHabField);
        JButton saveButton = new JButton("Guardar habitación");
        saveButton.addActionListener(e -> saveHabitacion());
        JButton reloadButton = new JButton("Consultar ocupación");
        reloadButton.addActionListener(e -> refreshHabitaciones());
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(saveButton, gbc);
        gbc.gridx = 1;
        panel.add(reloadButton, gbc);
        return panel;
    }

    private JPanel buildTables() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 8, 8));
        JTable hogarTable = new JTable(hogarModel);
        JTable habitacionTable = new JTable(habitacionModel);
        hogarTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && hogarTable.getSelectedRow() >= 0) {
                Long id = Long.valueOf(hogarTable.getValueAt(hogarTable.getSelectedRow(), 0).toString());
                selectHogarInCombo(id);
                refreshHabitaciones();
            }
        });
        panel.add(new JScrollPane(hogarTable));
        panel.add(new JScrollPane(habitacionTable));
        return panel;
    }

    private void saveHogar() {
        try {
            controller.crearHogar(nombreField.getText(), direccionField.getText(), Integer.parseInt(capacidadField.getText()), telefonoField.getText());
            clearHogarFields();
            refreshAll();
            DialogUtil.info(this, "Hogar registrado correctamente.");
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void saveHabitacion() {
        try {
            HogarGerontologico hogar = (HogarGerontologico) hogarCombo.getSelectedItem();
            if (hogar == null) {
                throw new IllegalArgumentException("Debe seleccionar un hogar.");
            }
            controller.crearHabitacion(hogar.getId(), numeroHabField.getText(),
                    (CategoriaServicio) tipoHabCombo.getSelectedItem(), Integer.parseInt(capacidadHabField.getText()));
            numeroHabField.setText("");
            capacidadHabField.setText("");
            refreshHabitaciones();
            DialogUtil.info(this, "Habitación registrada correctamente.");
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void refreshAll() {
        List<HogarGerontologico> hogares = controller.listarHogares();
        hogarModel.setRowCount(0);
        hogarCombo.removeAllItems();
        for (HogarGerontologico hogar : hogares) {
            hogarCombo.addItem(hogar);
            int ocupacion = controller.listarHabitaciones(hogar.getId()).stream()
                    .mapToInt(Habitacion::obtenerOcupacionActual)
                    .sum();
            hogarModel.addRow(new Object[]{hogar.getId(), hogar.getNombre(), hogar.getDireccion(), hogar.getCapacidad(), ocupacion});
        }
        refreshHabitaciones();
    }

    private void refreshHabitaciones() {
        habitacionModel.setRowCount(0);
        HogarGerontologico hogar = (HogarGerontologico) hogarCombo.getSelectedItem();
        if (hogar == null) {
            return;
        }
        for (Habitacion habitacion : controller.listarHabitaciones(hogar.getId())) {
            habitacion.actualizarEstadoPorOcupacion();
            habitacionModel.addRow(new Object[]{habitacion.getId(), habitacion.getNumero(), habitacion.getTipo(),
                    habitacion.getCapacidad(), habitacion.obtenerOcupacionActual(), habitacion.getEstado()});
        }
    }

    private void selectHogarInCombo(Long hogarId) {
        for (int i = 0; i < hogarCombo.getItemCount(); i++) {
            if (hogarCombo.getItemAt(i).getId().equals(hogarId)) {
                hogarCombo.setSelectedIndex(i);
                return;
            }
        }
    }

    private void clearHogarFields() {
        nombreField.setText("");
        direccionField.setText("");
        capacidadField.setText("");
        telefonoField.setText("");
    }

    private GridBagConstraints constraints() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        return gbc;
    }

    private void addRow(JPanel panel, GridBagConstraints gbc, int row, String label, java.awt.Component component) {
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = row;
        panel.add(new JLabel(label), gbc);
        gbc.gridx = 1;
        panel.add(component, gbc);
    }
}
