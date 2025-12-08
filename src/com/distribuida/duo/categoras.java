package com.distribuida.duo;
import com.distribuida.Categorias;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public interface categoras {


    class CategoriaForm extends JFrame {

        private final JTextField txtId;
        private final JTextField txtNombre;
        private final JTextArea txtDescripcion;
        private final JTable tablaCategorias;

        private final DefaultTableModel modelo;
        private final ArrayList<Categorias> listaCategorias = new ArrayList<>();

        public CategoriaForm() {
            setTitle("Gestión de Categorías");
            setSize(600, 500);
            setLocationRelativeTo(null);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLayout(new BorderLayout());

            // PANEL SUPERIOR - FORMULARIO
            JPanel panelForm = new JPanel(new GridLayout(3, 2, 5, 5));

            txtId = new JTextField();
            txtNombre = new JTextField();
            txtDescripcion = new JTextArea(3, 20);
            txtDescripcion.setLineWrap(true);

            panelForm.add(new JLabel("ID: "));
            panelForm.add(txtId);

            panelForm.add(new JLabel("Nombre: "));
            panelForm.add(txtNombre);

            panelForm.add(new JLabel("Descripción: "));
            panelForm.add(new JScrollPane(txtDescripcion));

            add(panelForm, BorderLayout.NORTH);

            // TABLA
            modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Descripción"}, 0);
            tablaCategorias = new JTable(modelo);

            add(new JScrollPane(tablaCategorias), BorderLayout.CENTER);

            // PANEL BOTONES
            JPanel panelBotones = new JPanel();

            JButton btnAgregar = new JButton("Agregar");
            JButton btnEliminar = new JButton("Eliminar");
            JButton btnLimpiar = new JButton("Limpiar");

            panelBotones.add(btnAgregar);
            panelBotones.add(btnEliminar);
            panelBotones.add(btnLimpiar);

            add(panelBotones, BorderLayout.SOUTH);

            // EVENTO: AGREGAR
            btnAgregar.addActionListener((ActionEvent e) -> agregarCategoria());

            // EVENTO: ELIMINAR
            btnEliminar.addActionListener((ActionEvent e) -> eliminarCategoria());

            // EVENTO: LIMPIAR
            btnLimpiar.addActionListener((ActionEvent e) -> limpiarCampos());
        }

        private void eliminarCategoria() {
        }

        private void agregarCategoria() {
            try {
                int id = Integer.parseInt(txtId.getText());
                String nombre = txtNombre.getText();
                String descripcion = txtDescripcion.getText();

                Categorias c = new Categorias(id, nombre, descripcion);
                listaCategorias.add(c);

                modelo.addRow(new Object[]{id, nombre, descripcion});
                limpiarCampos();

                JOptionPane.showMessageDialog(this, "Categorías agregada correctamente.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: Verifica los datos.");
            }
        }

        private void eliminarCategorias() {
            int fila = tablaCategorias.getSelectedRow();
            if (fila >= 0) {
                modelo.removeRow(fila);
                listaCategorias.remove(fila);
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una fila primero.");
            }
        }

        private void limpiarCampos() {
            txtId.setText("");
            txtNombre.setText("");
            txtDescripcion.setText("");
        }

        static void main(String[] args) {
            new CategoriaForm().setVisible(true);
        }
    }


}
