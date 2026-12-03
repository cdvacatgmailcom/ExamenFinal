package ec.ups.buscaminas.controlador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;

import ec.ups.buscaminas.excepciones.PersistenciaException;
import ec.ups.buscaminas.modelo.EstadoJuego;
import ec.ups.buscaminas.modelo.Juego;
import ec.ups.buscaminas.modelo.Tablero;
import ec.ups.buscaminas.persistencia.Almacenamiento;
import ec.ups.buscaminas.vista.AccionesJuego;
import ec.ups.buscaminas.vista.VistaJuego;

class ControladorGraficoTest {

    /** Vista simulada: registra lo que el controlador le pide mostrar. */
    private static class VistaFalsa implements VistaJuego {
        String nombre = "Ana";
        boolean respuestaConfirmar = false;
        int actualizaciones;
        int resultados;
        String ultimoError;
        String ultimoMensaje;

        @Override public void setAcciones(AccionesJuego acciones) { }
        @Override public void mostrarJuego(Juego juego) { actualizaciones++; }
        @Override public void mostrarMensaje(String mensaje) { ultimoMensaje = mensaje; }
        @Override public void mostrarError(String mensaje) { ultimoError = mensaje; }
        @Override public void mostrarResultado(Juego juego) { resultados++; }
        @Override public String pedirNombre(String sugerido) { return nombre; }
        @Override public boolean confirmar(String pregunta) { return respuestaConfirmar; }
    }

    /** Almacenamiento en memoria para no tocar el disco. */
    private static class AlmacenamientoFalso implements Almacenamiento {
        Juego guardado;

        @Override public void guardar(Juego juego, Path ruta) { guardado = juego; }

        @Override public Juego cargar(Path ruta) throws PersistenciaException {
            if (guardado == null) {
                throw new PersistenciaException("No existe una partida guardada en " + ruta);
            }
            return guardado;
        }
    }

    /** Tablero 3x3 con minas en las cuatro esquinas: ninguna casilla segura expande a sus vecinas. */
    private static Tablero tableroConMinasEnEsquinas() {
        return Tablero.conMinasEn(3, new int[][] {{0, 0}, {0, 2}, {2, 0}, {2, 2}});
    }

    private ControladorGrafico crear(VistaFalsa vista, AlmacenamientoFalso almacenamiento) {
        ControladorGrafico controlador = new ControladorGrafico(vista, almacenamiento, Path.of("no-usado.dat"),
                ControladorGraficoTest::tableroConMinasEnEsquinas);
        controlador.nuevaPartida();
        return controlador;
    }

    @Test
    void nuevaPartidaMuestraElTablero() {
        VistaFalsa vista = new VistaFalsa();
        crear(vista, new AlmacenamientoFalso());
        assertEquals(1, vista.actualizaciones);
    }

    @Test
    void descubrirUnaMinaTerminaLaPartida() {
        VistaFalsa vista = new VistaFalsa();
        ControladorGrafico controlador = crear(vista, new AlmacenamientoFalso());
        controlador.descubrir(0, 0);
        assertEquals(1, vista.resultados);
    }

    @Test
    void despuesDeTerminarSeIgnoranLosClics() {
        VistaFalsa vista = new VistaFalsa();
        ControladorGrafico controlador = crear(vista, new AlmacenamientoFalso());
        controlador.descubrir(0, 0);
        int actualizaciones = vista.actualizaciones;
        controlador.descubrir(1, 1);
        controlador.alternarMarca(1, 1);
        assertEquals(actualizaciones, vista.actualizaciones);
        assertNull(vista.ultimoError);
    }

    @Test
    void descubrirUnaCasillaMarcadaMuestraError() {
        VistaFalsa vista = new VistaFalsa();
        ControladorGrafico controlador = crear(vista, new AlmacenamientoFalso());
        controlador.alternarMarca(1, 1);
        controlador.descubrir(1, 1);
        assertNotNull(vista.ultimoError);
        assertTrue(vista.ultimoError.contains("B2"));
    }

    @Test
    void descubrirDosVecesLaMismaCasillaMuestraError() {
        VistaFalsa vista = new VistaFalsa();
        ControladorGrafico controlador = crear(vista, new AlmacenamientoFalso());
        controlador.descubrir(1, 1);
        controlador.descubrir(1, 1);
        assertNotNull(vista.ultimoError);
    }

    @Test
    void guardarYCargarRecuperanLaPartida() {
        VistaFalsa vista = new VistaFalsa();
        AlmacenamientoFalso almacenamiento = new AlmacenamientoFalso();
        ControladorGrafico controlador = crear(vista, almacenamiento);
        controlador.guardarPartida();
        assertNotNull(almacenamiento.guardado);
        assertTrue(vista.ultimoMensaje.startsWith("Partida guardada"));

        controlador.cargarPartida();
        assertTrue(vista.ultimoMensaje.contains("Ana"));
    }

    @Test
    void cargarSinPartidaGuardadaMuestraError() {
        VistaFalsa vista = new VistaFalsa();
        ControladorGrafico controlador = crear(vista, new AlmacenamientoFalso());
        controlador.cargarPartida();
        assertNotNull(vista.ultimoError);
    }

    @Test
    void siSeCancelaElNombreSeUsaElPorDefecto() {
        VistaFalsa vista = new VistaFalsa();
        vista.nombre = null;
        ControladorGrafico controlador = crear(vista, new AlmacenamientoFalso());
        assertEquals("Jugador", controlador.getJuego().getJugador().getNombre());
    }

    @Test
    void ganarMuestraElResultado() {
        VistaFalsa vista = new VistaFalsa();
        ControladorGrafico controlador = crear(vista, new AlmacenamientoFalso());
        // Las 5 casillas seguras (todas excepto las esquinas) se descubren una a una.
        for (int[] c : new int[][] {{0, 1}, {1, 0}, {1, 1}, {1, 2}}) {
            controlador.descubrir(c[0], c[1]);
            assertEquals(0, vista.resultados);
        }
        controlador.descubrir(2, 1);
        assertEquals(1, vista.resultados);
        assertEquals(EstadoJuego.VICTORIA, controlador.getJuego().getEstado());
    }
}
