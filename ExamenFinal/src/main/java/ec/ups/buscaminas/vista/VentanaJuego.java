package ec.ups.buscaminas.vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.UIManager;

import ec.ups.buscaminas.modelo.Casilla;
import ec.ups.buscaminas.modelo.Juego;
import ec.ups.buscaminas.modelo.Tablero;

/** Vista gráfica (Swing): clic izquierdo descubre, clic derecho marca. Sin reglas del juego. */
public class VentanaJuego extends JFrame implements VistaJuego {
    private static final long serialVersionUID = 1L;

    private static final int LADO_CASILLA = 44;
    private static final Color CUBIERTA = new Color(176, 190, 197);
    private static final Color DESCUBIERTA = new Color(236, 239, 241);
    private static final Color MINA = new Color(229, 115, 115);
    private static final Color MARCA = new Color(255, 183, 77);
    private static final Color[] COLORES_NUMERO = {
        Color.BLACK, new Color(25, 118, 210), new Color(56, 142, 60), new Color(211, 47, 47),
        new Color(74, 20, 140), new Color(141, 110, 99), new Color(0, 131, 143), Color.BLACK, Color.DARK_GRAY
    };

    private final JLabel resumen = new JLabel(" ", SwingConstants.CENTER);
    private final JLabel estado = new JLabel(" ", SwingConstants.CENTER);
    private final JPanel panelTablero = new JPanel();
    private JButton[][] botones = new JButton[0][0];
    private AccionesJuego acciones;

    public VentanaJuego() {
        super("Buscaminas - UPS");
        usarAparienciaMultiplataforma();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(6, 6));
        setJMenuBar(crearMenu());

        resumen.setFont(resumen.getFont().deriveFont(Font.BOLD, 14f));
        resumen.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        estado.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        add(resumen, BorderLayout.NORTH);
        add(panelTablero, BorderLayout.CENTER);
        add(estado, BorderLayout.SOUTH);
    }

    private static void usarAparienciaMultiplataforma() {
        try {
            // Metal respeta los colores de fondo de los botones en todos los sistemas.
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // Si falla se usa la apariencia por defecto; el juego sigue funcionando.
        }
    }

    private JMenuBar crearMenu() {
        JMenu menu = new JMenu("Partida");
        menu.add(item("Nueva partida", "control N", () -> acciones.nuevaPartida()));
        menu.add(item("Guardar", "control S", () -> acciones.guardarPartida()));
        menu.add(item("Cargar", "control O", () -> acciones.cargarPartida()));
        menu.addSeparator();
        menu.add(item("Salir", "control Q", this::dispose));
        JMenuBar barra = new JMenuBar();
        barra.add(menu);
        return barra;
    }

    private JMenuItem item(String texto, String atajo, Runnable accion) {
        JMenuItem item = new JMenuItem(texto);
        item.setAccelerator(KeyStroke.getKeyStroke(atajo));
        item.addActionListener(e -> accion.run());
        return item;
    }

    @Override
    public void setAcciones(AccionesJuego acciones) {
        this.acciones = acciones;
    }

    @Override
    public void mostrarJuego(Juego juego) {
        Tablero tablero = juego.getTablero();
        if (botones.length != tablero.getTamano()) {
            construirCuadricula(tablero.getTamano());
        }
        for (int f = 0; f < tablero.getTamano(); f++) {
            for (int c = 0; c < tablero.getTamano(); c++) {
                pintar(botones[f][c], tablero.getCasilla(f, c));
            }
        }
        resumen.setText(String.format("Jugador: %s   |   Movimientos: %d   |   Minas restantes: %d",
                juego.getJugador().getNombre(), juego.getJugador().getMovimientos(),
                tablero.getTotalMinas() - tablero.contarMarcadas()));
        estado.setForeground(Color.DARK_GRAY);
        estado.setText(juego.estaEnCurso() ? "Clic izquierdo: descubrir  |  Clic derecho: marcar" : " ");
    }

    private void construirCuadricula(int tamano) {
        panelTablero.removeAll();
        panelTablero.setLayout(new GridLayout(tamano + 1, tamano + 1, 2, 2));
        panelTablero.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        botones = new JButton[tamano][tamano];

        panelTablero.add(new JLabel());
        for (int c = 1; c <= tamano; c++) {
            panelTablero.add(etiqueta(String.valueOf(c)));
        }
        for (int f = 0; f < tamano; f++) {
            panelTablero.add(etiqueta(String.valueOf((char) ('A' + f))));
            for (int c = 0; c < tamano; c++) {
                botones[f][c] = crearBoton(f, c);
                panelTablero.add(botones[f][c]);
            }
        }
        panelTablero.setPreferredSize(new Dimension((tamano + 1) * LADO_CASILLA, (tamano + 1) * LADO_CASILLA));
        pack();
        setLocationRelativeTo(null);
        panelTablero.revalidate();
        panelTablero.repaint();
    }

    private JLabel etiqueta(String texto) {
        JLabel label = new JLabel(texto, SwingConstants.CENTER);
        label.setFont(label.getFont().deriveFont(Font.BOLD));
        return label;
    }

    private JButton crearBoton(int fila, int columna) {
        JButton boton = new JButton();
        boton.setFocusPainted(false);
        boton.setMargin(new java.awt.Insets(0, 0, 0, 0));
        boton.setFont(boton.getFont().deriveFont(Font.BOLD, 18f));
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (acciones == null) {
                    return;
                }
                if (e.getButton() == MouseEvent.BUTTON3) {
                    acciones.alternarMarca(fila, columna);
                } else if (e.getButton() == MouseEvent.BUTTON1) {
                    acciones.descubrir(fila, columna);
                }
            }
        });
        return boton;
    }

    /** Traduce el estado de una casilla (del modelo) a su aspecto visual. */
    private void pintar(JButton boton, Casilla casilla) {
        boton.setForeground(Color.BLACK);
        if (casilla.estaDescubierta()) {
            boolean mina = casilla.esMina();
            boton.setBackground(mina ? MINA : DESCUBIERTA);
            boton.setText(textoDescubierta(casilla));
            if (!mina) {
                boton.setForeground(COLORES_NUMERO[casilla.getMinasAdyacentes()]);
            }
        } else if (casilla.estaMarcada()) {
            boton.setBackground(MARCA);
            boton.setText("F");
            boton.setForeground(new Color(183, 28, 28));
        } else {
            boton.setBackground(CUBIERTA);
            boton.setText("");
        }
    }

    private String textoDescubierta(Casilla casilla) {
        String simbolo = casilla.simboloDescubierto();
        return "V".equals(simbolo) ? "" : simbolo;
    }

    @Override
    public void mostrarMensaje(String mensaje) {
        estado.setForeground(Color.DARK_GRAY);
        estado.setText(mensaje);
    }

    @Override
    public void mostrarError(String mensaje) {
        estado.setForeground(new Color(198, 40, 40));
        estado.setText(mensaje);
    }

    @Override
    public void mostrarResultado(Juego juego) {
        String texto = switch (juego.getEstado()) {
            case VICTORIA -> "¡Felicidades " + juego.getJugador().getNombre() + "! Ganaste en "
                    + juego.getJugador().getMovimientos() + " movimientos.";
            case DERROTA -> "¡BOOM! Descubriste una mina. Perdiste.";
            default -> "La partida sigue en curso.";
        };
        JOptionPane.showMessageDialog(this, texto, "Fin de la partida",
                juego.getEstado() == ec.ups.buscaminas.modelo.EstadoJuego.VICTORIA
                        ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.WARNING_MESSAGE);
    }

    @Override
    public String pedirNombre(String sugerido) {
        Object nombre = JOptionPane.showInputDialog(this, "Nombre del jugador:", "Nueva partida",
                JOptionPane.QUESTION_MESSAGE, null, null, sugerido);
        return nombre == null ? null : nombre.toString();
    }

    @Override
    public boolean confirmar(String pregunta) {
        return JOptionPane.showConfirmDialog(this, pregunta, "Buscaminas",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }
}
