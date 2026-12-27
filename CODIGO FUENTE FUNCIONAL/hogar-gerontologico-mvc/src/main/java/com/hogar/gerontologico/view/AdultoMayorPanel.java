package com.hogar.gerontologico.view;

import com.hogar.gerontologico.controller.AdultoMayorController;
import com.hogar.gerontologico.model.AdultoMayor;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class AdultoMayorPanel extends JPanel {
    private final AdultoMayorController controller = new AdultoMayorController();
    private final JTextField searchField = new JTextField(30);
    private final DefaultTableModel tableModel = new DefaultTableModel(new String[]{"ID", "Nombre", "Documento", "Edad", "Categoría", "Estado", "Acudiente", "Ubicación"}, 0);

    public AdultoMayorPanel() {
        setLayout(new BorderLayout(8, 8));
        add(buildTopBar(), BorderLayout.NORTH);
        add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);
        refreshActivos();
    }

    private JPanel buildTopBar() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton refreshButton = new JButton("Consultar activos");
        refreshButton.addActionListener(e -> refreshActivos());
        JButton searchButton = new JButton("Buscar");
        searchButton.addActionListener(e -> search());
        panel.add(searchField);
        panel.add(searchButton);
        panel.add(refreshButton);
        return panel;
    }

    private void refreshActivos() {
        tableModel.setRowCount(0);
        for (AdultoMayor adulto : controller.listarActivos()) {
            addAdultoRow(adulto);
        }
    }

    private void search() {
        try {
            tableModel.setRowCount(0);
            for (AdultoMayor adulto : controller.buscar(searchField.getText())) {
                addAdultoRow(adulto);
            }
        } catch (Exception ex) {
            DialogUtil.error(this, ex);
        }
    }

    private void addAdultoRow(AdultoMayor adulto) {
        String ubicacion = adulto.getHabitacion() == null
                ? "Sin asignar"
                : adulto.getHabitacion().getHogar().getNombre() + " / Hab. " + adulto.getHabitacion().getNumero();
        tableModel.addRow(new Object[]{
                adulto.getId(),
                adulto.getNombre(),
                adulto.getDocumento(),
                adulto.calcularEdad(),
                adulto.getCategoria(),
                adulto.getEstado(),
                adulto.getAcudiente() == null ? "Sin acudiente" : adulto.getAcudiente().getNombre(),
                ubicacion
        });
    }
}
