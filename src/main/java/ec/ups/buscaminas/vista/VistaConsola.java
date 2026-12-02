package ec.ups.buscaminas.vista;

import java.util.NoSuchElementException;
import java.util.Scanner;

import ec.ups.buscaminas.modelo.Casilla;
import ec.ups.buscaminas.modelo.Juego;
import ec.ups.buscaminas.modelo.Tablero;

/** Vista (MVC): solo entrada y salida por consola, sin reglas del juego. */
public class VistaConsola {
    private static final String CUBIERTA = "#";
    private static final String MARCADA = "F";

    private final Scanner scanner;

    public VistaConsola(Scanner scanner) {
        this.scanner = scanner;
    }

    public void mostrarBienvenida() {
        System.out.println("=====================================");
        System.out.println("        BUSCAMINAS EN CONSOLA");
        System.out.println("=====================================");
        System.out.println("Comandos:");
        System.out.println("  A5     descubrir la casilla A5 (letras A-J, números 1-10)");
        System.out.println("  M A5   marcar / desmarcar A5 como posible mina");
        System.out.println("  G      guardar partida      C   cargar partida");
        System.out.println("  S      salir");
        System.out.println("Símbolos: # cubierta | F marcada | V vacía | 1-8 minas cercanas | X mina");
    }

    public void mostrarTablero(Tablero tablero) {
        StringBuilder sb = new StringBuilder("\n    ");
        for (int c = 1; c <= tablero.getTamano(); c++) {
            sb.append(String.format("%-3d", c));
        }
        sb.append('\n');
        for (int f = 0; f < tablero.getTamano(); f++) {
            sb.append(String.format(" %c  ", (char) ('A' + f)));
            for (int c = 0; c < tablero.getTamano(); c++) {
                sb.append(String.format("%-3s", simbolo(tablero.getCasilla(f, c))));
            }
            sb.append('\n');
        }
        System.out.print(sb);
    }

    private String simbolo(Casilla casilla) {
        if (casilla.estaDescubierta()) {
            return casilla.simboloDescubierto();
        }
        return casilla.estaMarcada() ? MARCADA : CUBIERTA;
    }

    public void mostrarResumen(Juego juego) {
        Tablero t = juego.getTablero();
        System.out.printf("Jugador: %s | Movimientos: %d | Minas: %d | Marcadas: %d%n",
                juego.getJugador().getNombre(), juego.getJugador().getMovimientos(),
                t.getTotalMinas(), t.contarMarcadas());
    }

    public void mostrarResultado(Juego juego) {
        switch (juego.getEstado()) {
            case VICTORIA -> System.out.println("¡Felicidades " + juego.getJugador().getNombre() + "! Ganaste.");
            case DERROTA -> System.out.println("¡BOOM! Descubriste una mina. Perdiste.");
            default -> System.out.println("La partida sigue en curso.");
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.out.println("[Error] " + mensaje);
    }

    public String pedirComando() {
        System.out.print("\nIngrese comando > ");
        return leerLinea("S");
    }

    public String pedirNombre() {
        System.out.print("Nombre del jugador: ");
        String nombre = leerLinea("Jugador");
        return nombre.isBlank() ? "Jugador" : nombre;
    }

    public boolean confirmar(String pregunta) {
        System.out.print(pregunta + " (s/n): ");
        return leerLinea("n").trim().equalsIgnoreCase("s");
    }

    /** Lee una línea; si la entrada se cierra devuelve el valor por defecto. */
    private String leerLinea(String porDefecto) {
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException e) {
            return porDefecto;
        }
    }
}
