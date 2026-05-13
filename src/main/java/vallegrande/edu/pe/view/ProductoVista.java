package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.ProductoController;
import vallegrande.edu.pe.model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProductoVista extends JFrame {
    private JTable tablaProductos;
    private DefaultTableModel modeloTabla;
    private JButton btnActualizar, btnAgregar, btnEliminar, btnVolver;
    private JTextField txtNombre, txtDescripcion, txtPrecio, txtStock;
    private ProductoController controller;
    private MainView mainView; // referencia al menú principal

    public ProductoVista(MainView mainView) {
        this.mainView = mainView;
        controller = new ProductoController();
        setTitle("GESTIÓN DE PRODUCTOS");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Título
        JLabel lblTitulo = new JLabel("GESTIÓN DE PRODUCTOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setOpaque(true);
        lblTitulo.setBackground(new Color(180, 0, 70));
        lblTitulo.setForeground(Color.WHITE);
        add(lblTitulo, BorderLayout.NORTH);

        // Tabla
        String[] columnas = {"ID", "Nombre", "Descripción", "Precio (S/.)", "Stock"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaProductos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaProductos);
        add(scrollPane, BorderLayout.CENTER);

        // Panel inferior
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelInferior.setBorder(BorderFactory.createTitledBorder("Gestión de Producto"));
        panelInferior.setBackground(new Color(245, 245, 245));

        txtNombre = new JTextField(10);
        txtDescripcion = new JTextField(15);
        txtPrecio = new JTextField(7);
        txtStock = new JTextField(5);

        btnAgregar = new JButton("Agregar");
        btnAgregar.setBackground(new Color(0, 120, 70));
        btnAgregar.setForeground(Color.WHITE);

        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(200, 0, 0));
        btnEliminar.setForeground(Color.WHITE);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.setBackground(new Color(180, 0, 70));
        btnActualizar.setForeground(Color.WHITE);

        btnVolver = new JButton("Volver");
        btnVolver.setBackground(new Color(100, 100, 100));
        btnVolver.setForeground(Color.WHITE);

        // Añadir componentes al panel
        panelInferior.add(new JLabel("Nombre:"));
        panelInferior.add(txtNombre);
        panelInferior.add(new JLabel("Descripción:"));
        panelInferior.add(txtDescripcion);
        panelInferior.add(new JLabel("Precio:"));
        panelInferior.add(txtPrecio);
        panelInferior.add(new JLabel("Stock:"));
        panelInferior.add(txtStock);
        panelInferior.add(btnAgregar);
        panelInferior.add(btnEliminar);
        panelInferior.add(btnActualizar);
        panelInferior.add(btnVolver); // 🔑 justo después de Actualizar

        add(panelInferior, BorderLayout.SOUTH);

        // Eventos CRUD
        btnAgregar.addActionListener(e -> {
            try {
                String nombre = txtNombre.getText();
                String descripcion = txtDescripcion.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());

                Producto nuevo = new Producto(0, nombre, descripcion, precio, stock);
                if(controller.insertarProducto(nuevo)){
                    cargarProductos();
                    JOptionPane.showMessageDialog(this, "Producto agregado correctamente.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnEliminar.addActionListener(e -> {
            int fila = tablaProductos.getSelectedRow();
            if (fila != -1) {
                int id = (int) modeloTabla.getValueAt(fila, 0);
                if(controller.eliminarProducto(id)){
                    cargarProductos();
                    JOptionPane.showMessageDialog(this, "Producto eliminado correctamente.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un producto para eliminar.");
            }
        });

        btnActualizar.addActionListener(e -> {
            int fila = tablaProductos.getSelectedRow();
            if (fila != -1) {
                int id = (int) modeloTabla.getValueAt(fila, 0);
                String nombre = txtNombre.getText();
                String descripcion = txtDescripcion.getText();
                double precio = Double.parseDouble(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());

                Producto actualizado = new Producto(id, nombre, descripcion, precio, stock);
                if(controller.actualizarProducto(actualizado)){
                    cargarProductos();
                    JOptionPane.showMessageDialog(this, "Producto actualizado correctamente.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un producto para actualizar.");
            }
        });

        // Evento Volver
        btnVolver.addActionListener(e -> {
            dispose(); // cerrar ProductoVista
            mainView.setVisible(true); // volver al mismo MainView
        });

        // Cargar datos iniciales
        cargarProductos();

        // Evento para seleccionar fila y mostrar datos en los campos
        tablaProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tablaProductos.getSelectedRow();
                txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                txtDescripcion.setText(modeloTabla.getValueAt(fila, 2).toString());
                txtPrecio.setText(modeloTabla.getValueAt(fila, 3).toString());
                txtStock.setText(modeloTabla.getValueAt(fila, 4).toString());
            }
        });
    }

    private void cargarProductos() {
        modeloTabla.setRowCount(0);
        List<Producto> productos = controller.obtenerProductos();
        for (Producto p : productos) {
            modeloTabla.addRow(new Object[]{p.getId(), p.getNombre(), p.getDescripcion(), p.getPrecio(), p.getStock()});
        }
    }
}
