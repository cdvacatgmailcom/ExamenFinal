package ec.ups.buscaminas.controlador;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.InputMismatchException;
import java.util.Random;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import ec.ups.buscaminas.excepciones.CoordenadaInvalidaException;
import ec.ups.buscaminas.excepciones.PersistenciaException;
import ec.ups.buscaminas.modelo.Juego;
import ec.ups.buscaminas.modelo.Jugador;
import ec.ups.buscaminas.modelo.Tablero;
import ec.ups.buscaminas.persistencia.Almacenamiento;
import ec.ups.buscaminas.vista.VistaConsola;

/** Controlador (MVC): interpreta los comandos, invoca al modelo y pide a la vista que muestre el resultado. */
public class ControladorJuego {
    private final VistaConsola vista;
    private final Almacenamiento almacenamiento;
    private final Path archivoPartida;
    private Juego juego;

    public ControladorJuego(VistaConsola vista, Almacenamiento almacenamiento, Path archivoPartida) {
        this.vista = vista;
        this.almacenamiento = almacenamiento;
        this.archivoPartida = archivoPartida;
    }

    public void iniciar() {
        vista.mostrarBienvenida();
        if (Files.exists(archivoPartida) && vista.confirmar("Hay una partida guardada. ¿Desea continuarla?")) {
            cargarPartida();
        }
        if (juego == null) {
            juego = crearPartidaNueva();
        }

        boolean continuar = true;
        while (continuar && juego.estaEnCurso()) {
            vista.mostrarTablero(juego.getTablero());
            vista.mostrarResumen(juego);
            continuar = procesar(vista.pedirComando());
        }

        if (juego.estaEnCurso()) {
            vista.mostrarMensaje("Hasta pronto.");
        } else {
            vista.mostrarTablero(juego.getTablero());
            vista.mostrarResultado(juego);
        }
    }

    private Juego crearPartidaNueva() {
        Jugador jugador = new Jugador(vista.pedirNombre());
        Tablero tablero = new Tablero(Tablero.TAMANO_POR_DEFECTO, Tablero.MINAS_POR_DEFECTO, new Random());
        return new Juego(jugador, tablero);
    }

    /** @return false si el jugador decide salir. */
    boolean procesar(String entrada) {
        String comando = entrada == null ? "" : entrada.trim().toUpperCase();
        try {
            switch (comando) {
                case "S":
                    return false;
                case "G":
                    guardarPartida();
                    break;
                case "C":
                    cargarPartida();
                    break;
                default:
                    ejecutarJugada(comando);
            }
        } catch (InputMismatchException | CoordenadaInvalidaException | ArrayIndexOutOfBoundsException e) {
            vista.mostrarError(e.getMessage() != null ? e.getMessage() : "Coordenada fuera del tablero.");
        } catch (CasillaYaDescubiertaException | CasillaMarcadaException e) {
            vista.mostrarError(e.getMessage());
        }
        return true;
    }

    private void ejecutarJugada(String comando) throws CasillaYaDescubiertaException, CasillaMarcadaException {
        if (comando.startsWith("M")) {
            Coordenada c = Coordenada.desde(comando.substring(1));
            juego.alternarMarca(c.fila(), c.columna());
        } else {
            Coordenada c = Coordenada.desde(comando);
            juego.descubrir(c.fila(), c.columna());
        }
    }

    private void guardarPartida() {
        try {
            almacenamiento.guardar(juego, archivoPartida);
            vista.mostrarMensaje("Partida guardada en " + archivoPartida);
        } catch (PersistenciaException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void cargarPartida() {
        try {
            juego = almacenamiento.cargar(archivoPartida);
            vista.mostrarMensaje("Partida cargada. Bienvenido de nuevo, " + juego.getJugador().getNombre() + ".");
        } catch (PersistenciaException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}
