package ec.ups.buscaminas.controlador;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Random;
import java.util.function.Supplier;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import ec.ups.buscaminas.excepciones.CoordenadaInvalidaException;
import ec.ups.buscaminas.excepciones.PersistenciaException;
import ec.ups.buscaminas.modelo.Juego;
import ec.ups.buscaminas.modelo.Jugador;
import ec.ups.buscaminas.modelo.Tablero;
import ec.ups.buscaminas.persistencia.Almacenamiento;
import ec.ups.buscaminas.vista.AccionesJuego;
import ec.ups.buscaminas.vista.VistaJuego;

/** Controlador (MVC) de la interfaz gráfica: recibe los eventos de la vista y actualiza el modelo. */
public class ControladorGrafico implements AccionesJuego {
    private static final String NOMBRE_POR_DEFECTO = "Jugador";

    private final VistaJuego vista;
    private final Almacenamiento almacenamiento;
    private final Path archivoPartida;
    private final Supplier<Tablero> fabricaTablero;
    private Juego juego;

    public ControladorGrafico(VistaJuego vista, Almacenamiento almacenamiento, Path archivoPartida) {
        this(vista, almacenamiento, archivoPartida,
                () -> new Tablero(Tablero.TAMANO_POR_DEFECTO, Tablero.MINAS_POR_DEFECTO, new Random()));
    }

    /** Permite inyectar la fábrica de tableros (pruebas con minas en posiciones conocidas). */
    public ControladorGrafico(VistaJuego vista, Almacenamiento almacenamiento, Path archivoPartida,
            Supplier<Tablero> fabricaTablero) {
        this.vista = vista;
        this.almacenamiento = almacenamiento;
        this.archivoPartida = archivoPartida;
        this.fabricaTablero = fabricaTablero;
        this.vista.setAcciones(this);
    }

    public void iniciar() {
        if (Files.exists(archivoPartida) && vista.confirmar("Hay una partida guardada. ¿Desea continuarla?")) {
            cargarPartida();
        }
        if (juego == null) {
            nuevaPartida();
        }
    }

    @Override
    public void nuevaPartida() {
        String sugerido = juego == null ? NOMBRE_POR_DEFECTO : juego.getJugador().getNombre();
        String nombre = vista.pedirNombre(sugerido);
        String valido = nombre == null || nombre.isBlank() ? sugerido : nombre;
        juego = new Juego(new Jugador(valido), fabricaTablero.get());
        vista.mostrarJuego(juego);
    }

    @Override
    public void descubrir(int fila, int columna) {
        if (!hayPartidaEnCurso()) {
            return;
        }
        try {
            juego.descubrir(fila, columna);
            vista.mostrarJuego(juego);
            if (!juego.estaEnCurso()) {
                terminarPartida();
            }
        } catch (CasillaYaDescubiertaException | CasillaMarcadaException | CoordenadaInvalidaException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    @Override
    public void alternarMarca(int fila, int columna) {
        if (!hayPartidaEnCurso()) {
            return;
        }
        try {
            juego.alternarMarca(fila, columna);
            vista.mostrarJuego(juego);
        } catch (CasillaYaDescubiertaException | CoordenadaInvalidaException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    @Override
    public void guardarPartida() {
        if (juego == null) {
            return;
        }
        try {
            almacenamiento.guardar(juego, archivoPartida);
            vista.mostrarMensaje("Partida guardada en " + archivoPartida);
        } catch (PersistenciaException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    @Override
    public void cargarPartida() {
        try {
            juego = almacenamiento.cargar(archivoPartida);
            vista.mostrarJuego(juego);
            vista.mostrarMensaje("Partida cargada. Bienvenido de nuevo, " + juego.getJugador().getNombre() + ".");
        } catch (PersistenciaException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    /** Partida actual (null mientras no se haya iniciado ninguna). */
    public Juego getJuego() {
        return juego;
    }

    private boolean hayPartidaEnCurso() {
        return juego != null && juego.estaEnCurso();
    }

    private void terminarPartida() {
        vista.mostrarResultado(juego);
        if (vista.confirmar("¿Desea jugar otra partida?")) {
            nuevaPartida();
        }
    }
}
