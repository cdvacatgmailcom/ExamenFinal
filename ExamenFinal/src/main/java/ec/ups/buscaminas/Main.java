package ec.ups.buscaminas;

import java.awt.GraphicsEnvironment;
import java.nio.file.Path;
import java.util.Scanner;

import javax.swing.SwingUtilities;

import ec.ups.buscaminas.controlador.ControladorGrafico;
import ec.ups.buscaminas.controlador.ControladorJuego;
import ec.ups.buscaminas.persistencia.AlmacenamientoBinario;
import ec.ups.buscaminas.vista.VentanaJuego;
import ec.ups.buscaminas.vista.VistaConsola;

/**
 * Punto de entrada: ensambla vista, persistencia y controlador.
 * Por defecto abre la interfaz gráfica; con el argumento {@code --consola} (o sin entorno gráfico) usa la consola.
 */
public class Main {
    private static final Path ARCHIVO_PARTIDA = Path.of("partida.dat");

    public static void main(String[] args) {
        boolean pideConsola = args.length > 0 && "--consola".equalsIgnoreCase(args[0]);
        if (pideConsola || GraphicsEnvironment.isHeadless()) {
            ejecutarConsola();
        } else {
            SwingUtilities.invokeLater(Main::ejecutarGrafico);
        }
    }

    private static void ejecutarGrafico() {
        VentanaJuego ventana = new VentanaJuego();
        ControladorGrafico controlador = new ControladorGrafico(ventana, new AlmacenamientoBinario(), ARCHIVO_PARTIDA);
        controlador.iniciar();
        ventana.setVisible(true);
    }

    private static void ejecutarConsola() {
        try (Scanner scanner = new Scanner(System.in)) {
            new ControladorJuego(new VistaConsola(scanner), new AlmacenamientoBinario(), ARCHIVO_PARTIDA).iniciar();
        }
    }
}
