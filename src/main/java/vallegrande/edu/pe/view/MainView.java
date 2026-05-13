package vallegrande.edu.pe.view;

import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    public MainView() {
        setTitle("Sistema de Gestión Empresarial");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Paleta de colores corporativos
        Color colorPrimario = new Color(33, 150, 243);   // azul moderno
        Color colorSecundario = new Color(25, 118, 210); // azul más oscuro
        Color colorBoton = new Color(0, 150, 136);       // verde elegante
        Color colorSalir = new Color(244, 67, 54);       // rojo para salir

        // Panel superior con logo y título
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(colorPrimario);
        panelSuperior.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, colorSecundario));

        // Logo (asegúrate que tutawayta.jpeg esté en src/main/resources/)
        ImageIcon logoIcon = new ImageIcon(getClass().getResource("/tutawayta.jpeg"));
        Image logoEscalado = logoIcon.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
        JLabel lblLogo = new JLabel(new ImageIcon(logoEscalado));
        lblLogo.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        // Título
        JLabel lblTitulo = new JLabel("Sistema de Gestión Empresarial", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        panelSuperior.add(lblLogo, BorderLayout.WEST);
        panelSuperior.add(lblTitulo, BorderLayout.CENTER);

        add(panelSuperior, BorderLayout.NORTH);

        // Panel central con bienvenida
        JPanel panelCentro = new JPanel(new GridLayout(2, 1, 10, 10));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(50, 30, 50, 30));
        panelCentro.setBackground(new Color(250, 250, 250));

        JLabel lblBienvenida = new JLabel("Bienvenido al sistema", SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Segoe UI", Font.PLAIN, 22));
        lblBienvenida.setForeground(colorSecundario);

        JLabel lblDescripcion = new JLabel("Seleccione un módulo para continuar", SwingConstants.CENTER);
        lblDescripcion.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblDescripcion.setForeground(Color.DARK_GRAY);

        panelCentro.add(lblBienvenida);
        panelCentro.add(lblDescripcion);

        add(panelCentro, BorderLayout.CENTER);

        // Panel inferior con botones estilizados
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 30));
        panelBotones.setBackground(new Color(245, 245, 245));

        JButton btnUsuarios = crearBoton("Usuarios", colorBoton, "/usuario.png");
        JButton btnProductos = crearBoton("Productos", colorBoton, "/producto.png");
        JButton btnSalir = crearBoton("Salir", colorSalir, "/salir.png");

        panelBotones.add(btnUsuarios);
        panelBotones.add(btnProductos);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.SOUTH);

        // Eventos
        btnUsuarios.addActionListener(e -> {
            this.setVisible(false);
            new UsuarioVista(this).setVisible(true);
        });

        btnProductos.addActionListener(e -> {
            this.setVisible(false);
            new ProductoVista(this).setVisible(true);
        });

        btnSalir.addActionListener(e -> System.exit(0));
    }

    // Método para crear botones con ícono y estilo moderno
    private JButton crearBoton(String texto, Color colorFondo, String iconPath) {
        JButton boton = new JButton(texto);
        boton.setPreferredSize(new Dimension(180, 50));
        boton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        boton.setBackground(colorFondo);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Bordes redondeados y sombra ligera
        boton.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colorFondo.darker(), 2, true),
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        ));

        // Cargar ícono si existe en resources
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource(iconPath));
            Image img = icon.getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
            boton.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            // Si no encuentra el ícono, no pasa nada
        }

        return boton;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainView().setVisible(true));
    }
}
