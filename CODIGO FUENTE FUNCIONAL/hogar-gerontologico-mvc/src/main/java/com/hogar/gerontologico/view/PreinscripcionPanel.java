package com.hogar.gerontologico.view;

import com.hogar.gerontologico.controller.HogarController;
import com.hogar.gerontologico.controller.PreinscripcionController;
import com.hogar.gerontologico.model.CategoriaServicio;
import com.hogar.gerontologico.model.Habitacion;
import com.hogar.gerontologico.model.Preinscripcion;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PreinscripcionPanel extends JPanel {
    private final PreinscripcionController controller = new PreinscripcionController();
    private final HogarController hogarController = new HogarController();

    private final JTextField acudienteNombreField = new JTextField(18);
    private final JTextField acudienteCorreoField = new JTextField(18);
    private final JTextField acudienteTelefonoField = new JTextField(12);
    private final JTextField acudienteDireccionField = new JTextField(18);
    private final JTextField adultoNombreField = new JTextField(18);
    private final JTextField adultoDocumentoField = new JTextField(12);
    private final JTextField adultoFechaField = new JTextField("1950-01-01", 10);
    private final JComboBox<CategoriaServicio> categoriaCombo = new JComboBox<>(CategoriaServicio.values());

    private final JTextField fechaProcesoField = new JTextField(LocalDate.now().toString(), 10);
    private final JTextField horaProcesoField = new JTextField("08:00", 6);
    private final JTextArea observacionesArea = new JTextArea(3, 20);
    private final JComboBox<Habitacion> habitacionCombo = new JComboBox<>();

    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"ID", "Fecha", "Acudiente", "Adulto", "Documento", "Categoría", "Estado", "Entrevista", "Visita"}, 0);
    private final JTable table = new JTable(tableModel);
    private Long selectedPreinscripcionId;
    private String rol;


    public PreinscripcionPanel(String rol) {
        this.rol = rol;

        setLayout(new BorderLayout(10, 10));
        add(buildForms(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> onSelectRow());
        categoriaCombo.addActionListener(e -> refreshHabitacionesDisponibles());

        refreshAll();
    }
    /* 
    public PreinscripcionPanel() {
        setLayout(new BorderLayout(10, 10));
        add(buildForms(), BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        table.getSelectionModel().addListSelectionListener(e -> onSelectRow());
        categoriaCombo.addActionListener(e -> refreshHabitacionesDisponibles());
        refreshAll();
    }
    */


    private JPanel buildForms() {

        JPanel wrapper;

        if ("ACUDIENTE".equalsIgnoreCase(rol)) {

            wrapper = new JPanel(new GridLayout(1, 1));
            wrapper.add(buildRegisterForm());

        } else {

            wrapper = new JPanel(new GridLayout(1, 2, 12, 12));
            wrapper.add(buildRegisterForm());
            wrapper.add(buildProcessForm());
        }

        return wrapper;
    }
    /* 
    private JPanel buildForms() {
        JPanel wrapper = new JPanel(new GridLayout(1, 2, 12, 12));
        wrapper.add(buildRegisterForm());
        wrapper.add(buildProcessForm());
        return wrapper;
    }
    */

    private JPanel buildRegisterForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(javax.swing.BorderFactory.createTitledBorder("Registrar preinscripción"));
        GridBagConstraints gbc = constraints();
        addRow(panel, gbc, 0, "Nombre acudiente", acudienteNombreField);
        addRow(panel, gbc, 1, "Correo acudiente", acudienteCorreoField);
        addRow(panel, gbc, 2, "Teléfono", acudienteTelefonoField);
        addRow(panel, gbc, 3, "Dirección", acudienteDireccionField);
        addRow(panel, gbc, 4, "Nombre adulto", adultoNombreField);
        addRow(panel, gbc, 5, "Documento adulto", adultoDocumentoField);
        addRow(panel, gbc, 6, "Fecha nacimiento", adultoFechaField);
        addRow(panel, gbc, 7, "Categoría solicitada", categoriaCombo);
        JButton saveButton = new JButton("Registrar solicitud");
        saveButton.addActionListener(e -> savePreinscripcion());
        gbc.gridx = 0; gbc.gridy = 8; gbc.gridwidth = 2;
        panel.add(saveButton, gbc);
        return panel;
    }

    private JPanel buildProcessForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(javax.swing.BorderFactory.createTitledBorder("Evaluación y admisión"));
        GridBagConstraints gbc = constraints();
        addRow(panel, gbc, 0, "Fecha", fechaProcesoField);
        addRow(panel, gbc, 1, "Hora", horaProcesoField);
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Observaciones"), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(observacionesArea), gbc);
        addRow(panel, gbc, 3, "Habitación disponible", habitacionCombo);

        JButton entrevistaButton = new JButton("Programar entrevista");
        entrevistaButton.addActionListener(e -> programarEntrevista());
        JButton visitaButton = new JButton("Programar visita");
        visitaButton.addActionListener(e -> programarVisita());
        JButton aprobarButton = new JButton("Aprobar y asignar");
        aprobarButton.addActionListener(e -> aprobar());
        JButton rechazarButton = new JButton("Rechazar");
        rechazarButton.addActionListener(e -> rechazar());
        JButton refreshButton = new JButton("Refrescar");
        refreshButton.addActionListener(e -> refreshAll());

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(entrevistaButton, gbc);
        gbc.gridx = 1;
        panel.add(visitaButton, gbc);
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(aprobarButton, gbc);
        gbc.gridx = 1;
        panel.add(rechazarButton, gbc);
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        panel.add(refreshButton, gbc);
        return panel;
    }

    private void savePreinscripcion() {
        try {
            controller.registrar(acudienteNombreField.getText(), acudienteCorreoField.getText(), acudienteTelefonoField.getText(),
                    acudienteDireccionField.getText(), adultoNombreField.getText(), adultoDocumentoField.getText(),
                    LocalDate.parse(adultoFechaField.getText()), (CategoriaServicio) categoriaCombo.getSelectedItem());
            clearRegisterFields();
            refreshAll();
            DialogUtil.info(this, "Preinscripción registrada correctamente.");
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void programarEntrevista() {
        try {
            requireSelected();
            controller.programarEntrevista(selectedPreinscripcionId, LocalDate.parse(fechaProcesoField.getText()),
                    LocalTime.parse(horaProcesoField.getText()), observacionesArea.getText());
            refreshAll();
            DialogUtil.info(this, "Entrevista programada.");
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void programarVisita() {
        try {
            requireSelected();
            controller.programarVisita(selectedPreinscripcionId, LocalDate.parse(fechaProcesoField.getText()),
                    LocalTime.parse(horaProcesoField.getText()), observacionesArea.getText());
            refreshAll();
            DialogUtil.info(this, "Visita diagnóstica programada.");
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void aprobar() {
        try {
            requireSelected();
            Habitacion habitacion = (Habitacion) habitacionCombo.getSelectedItem();
            if (habitacion == null) {
                throw new IllegalArgumentException("Debe seleccionar una habitación disponible.");
            }
            controller.aprobarYAsignar(selectedPreinscripcionId, habitacion.getId());
            refreshAll();
            DialogUtil.info(this, "Aspirante aprobado y habitación asignada.");
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void rechazar() {
        try {
            requireSelected();
            controller.rechazar(selectedPreinscripcionId);
            refreshAll();
            DialogUtil.info(this, "Solicitud rechazada.");
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void refreshAll() {
        tableModel.setRowCount(0);
        List<Preinscripcion> preinscripciones = controller.listar();
        for (Preinscripcion p : preinscripciones) {
            tableModel.addRow(new Object[]{
                    p.getId(),
                    p.getFecha(),
                    p.getAcudiente().getNombre(),
                    p.getAdulto().getNombre(),
                    p.getAdulto().getDocumento(),
                    p.getCategoriaSolicitada(),
                    p.getEstado(),
                    p.getEntrevista() == null ? "No" : p.getEntrevista().getFecha() + " " + p.getEntrevista().getHora(),
                    p.getVisitaDiagnostica() == null ? "No" : p.getVisitaDiagnostica().getFecha() + " " + p.getVisitaDiagnostica().getHora()
            });
        }
        refreshHabitacionesDisponibles();
    }

    private void refreshHabitacionesDisponibles() {
        habitacionCombo.removeAllItems();
        CategoriaServicio categoria = (CategoriaServicio) categoriaCombo.getSelectedItem();
        if (categoria == null) return;
        for (Habitacion h : hogarController.listarHabitacionesDisponibles(categoria)) {
            habitacionCombo.addItem(h);
        }
    }

    private void onSelectRow() {
        if (table.getSelectedRow() >= 0) {
            selectedPreinscripcionId = Long.valueOf(table.getValueAt(table.getSelectedRow(), 0).toString());
            Object categoria = table.getValueAt(table.getSelectedRow(), 5);
            if (categoria instanceof CategoriaServicio cs) {
                categoriaCombo.setSelectedItem(cs);
            }
        }
    }

    private void requireSelected() {
        if (selectedPreinscripcionId == null) {
            throw new IllegalArgumentException("Seleccione una preinscripción de la tabla.");
        }
    }

    private void clearRegisterFields() {
        acudienteNombreField.setText("");
        acudienteCorreoField.setText("");
        acudienteTelefonoField.setText("");
        acudienteDireccionField.setText("");
        adultoNombreField.setText("");
        adultoDocumentoField.setText("");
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
