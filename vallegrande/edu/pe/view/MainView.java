package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainView extends JFrame {

    public MainView() {
        setTitle("Sistema de Gestión Empresarial");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        setBackground(new Color(240, 240, 240));

        // Panel superior con logo y título
        JPanel panelEncabezado = new JPanel(new BorderLayout(20, 0));
        panelEncabezado.setBackground(new Color(20, 40, 80));
        panelEncabezado.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Logo
        ImageIcon logoIcon = new ImageIcon("view/tutawayta.jpeg");
        Image logoRedimensionada = logoIcon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(logoRedimensionada));
        panelEncabezado.add(lblLogo, BorderLayout.WEST);

        // Título
        JLabel lblTitulo = new JLabel("Sistema de Gestión Empresarial");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(100, 200, 255));
        panelEncabezado.add(lblTitulo, BorderLayout.CENTER);

        add(panelEncabezado, BorderLayout.NORTH);

        // Panel central
        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new BoxLayout(panelCentro, BoxLayout.Y_AXIS));
        panelCentro.setBackground(new Color(240, 240, 240));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JLabel lblBienvenida = new JLabel("¡Bienvenido al Sistema!");
        lblBienvenida.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblBienvenida.setForeground(new Color(20, 40, 80));
        lblBienvenida.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblDescripcion = new JLabel("Seleccione un módulo para continuar");
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblDescripcion.setForeground(new Color(80, 80, 80));
        lblDescripcion.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelCentro.add(Box.createVerticalStrut(20));
        panelCentro.add(lblBienvenida);
        panelCentro.add(Box.createVerticalStrut(10));
        panelCentro.add(lblDescripcion);
        panelCentro.add(Box.createVerticalGlue());

        add(panelCentro, BorderLayout.CENTER);

        // Panel inferior con botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 25));
        panelBotones.setBackground(new Color(240, 240, 240));

        JButton btnUsuarios = crearBoton("👥 Usuarios");
        JButton btnProductos = crearBoton("📦 Productos");
        JButton btnSalir = crearBoton("❌ Salir");

        btnUsuarios.addActionListener(e -> {
            this.setVisible(false);
            new UsuarioVista(this).setVisible(true);
        });

        btnProductos.addActionListener(e -> {
            this.setVisible(false);
            new ProductoVista(this).setVisible(true);
        });

        btnSalir.addActionListener(e -> System.exit(0));

        panelBotones.add(btnUsuarios);
        panelBotones.add(btnProductos);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setPreferredSize(new Dimension(160, 50));
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBackground(new Color(0, 150, 200));
        boton.setForeground(Color.WHITE);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setRoundedCorners(10);

        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(new Color(0, 180, 230));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(new Color(0, 150, 200));
            }
        });

        return boton;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainView().setVisible(true));
    }
}

