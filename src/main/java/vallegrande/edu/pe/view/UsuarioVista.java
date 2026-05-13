package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.UsuarioController;
import vallegrande.edu.pe.model.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class UsuarioVista extends JFrame {
    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;
    private JButton btnActualizar, btnAgregar, btnEliminar, btnVolver;
    private JTextField txtNombre, txtCorreo;
    private UsuarioController controller;
    private MainView mainView;

    public UsuarioVista(MainView mainView) {
        this.mainView = mainView;
        controller = new UsuarioController();
        setTitle("GESTIÓN DE USUARIOS");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("GESTIÓN DE USUARIOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(0, 120, 70));
        lblTitulo.setForeground(Color.WHITE);
        add(lblTitulo, BorderLayout.NORTH);

        String[] columnas = {"ID", "Nombre", "Correo"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaUsuarios = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaUsuarios);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelInferior.setBorder(BorderFactory.createTitledBorder("Gestión de Usuario"));
        panelInferior.setBackground(new Color(245, 245, 245));

        txtNombre = new JTextField(10);
        txtCorreo = new JTextField(15);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBackground(new Color(0, 120, 70));
        btnAgregar.setForeground(Color.WHITE);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(200, 0, 0));
        btnEliminar.setForeground(Color.WHITE);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBackground(new Color(0, 100, 200));
        btnActualizar.setForeground(Color.WHITE);

        btnVolver = new JButton("Volver");
        btnVolver.setBackground(new Color(100, 100, 100));
        btnVolver.setForeground(Color.WHITE);

        panelInferior.add(new JLabel("Nombre:"));
        panelInferior.add(txtNombre);
        panelInferior.add(new JLabel("Correo:"));
        panelInferior.add(txtCorreo);
        panelInferior.add(btnAgregar);
        panelInferior.add(btnEliminar);
        panelInferior.add(btnActualizar);
        panelInferior.add(btnVolver);

        add(panelInferior, BorderLayout.SOUTH);

        // Eventos CRUD
        btnAgregar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            String correo = txtCorreo.getText();
            Usuario nuevo = new Usuario(0, nombre, correo);
            if(controller.insertarUsuario(nuevo)){
                cargarUsuarios();
                JOptionPane.showMessageDialog(this, "Usuario agregado correctamente.");
            }
        });

        btnEliminar.addActionListener(e -> {
            int fila = tablaUsuarios.getSelectedRow();
            if (fila != -1) {
                int id = (int) modeloTabla.getValueAt(fila, 0);
                if(controller.eliminarUsuario(id)){
                    cargarUsuarios();
                    JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente.");
                }
            }
        });

        btnActualizar.addActionListener(e -> {
            int fila = tablaUsuarios.getSelectedRow();
            if (fila != -1) {
                int id = (int) modeloTabla.getValueAt(fila, 0);
                String nombre = txtNombre.getText();
                String correo = txtCorreo.getText();
                Usuario actualizado = new Usuario(id, nombre, correo);
                if(controller.actualizarUsuario(actualizado)){
                    cargarUsuarios();
                    JOptionPane.showMessageDialog(this, "Usuario actualizado correctamente.");
                }
            }
        });

        btnVolver.addActionListener(e -> {
            dispose(); // cerrar UsuarioVista
            mainView.setVisible(true); // volver al mismo MainView
        });

        cargarUsuarios();
    }

    private void cargarUsuarios() {
        modeloTabla.setRowCount(0);
        List<Usuario> usuarios = controller.obtenerUsuarios();
        for (Usuario u : usuarios) {
            modeloTabla.addRow(new Object[]{u.getId(), u.getNombre(), u.getCorreo()});
        }
    }
}
