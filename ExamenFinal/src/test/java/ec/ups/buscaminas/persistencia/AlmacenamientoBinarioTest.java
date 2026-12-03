package ec.ups.buscaminas.persistencia;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import ec.ups.buscaminas.excepciones.PersistenciaException;
import ec.ups.buscaminas.modelo.EstadoJuego;
import ec.ups.buscaminas.modelo.Juego;
import ec.ups.buscaminas.modelo.Jugador;
import ec.ups.buscaminas.modelo.Tablero;

class AlmacenamientoBinarioTest {
    private final Almacenamiento almacenamiento = new AlmacenamientoBinario();

    @TempDir
    Path carpeta;

    @Test
    void guardaYRecuperaElEstadoDeLaPartida() throws Exception {
        Juego original = new Juego(new Jugador("Luis"), Tablero.conMinasEn(3, new int[][] { { 0, 0 } }));
        original.descubrir(1, 1);
        original.alternarMarca(2, 0);

        Path archivo = carpeta.resolve("partida.dat");
        almacenamiento.guardar(original, archivo);
        Juego recuperado = almacenamiento.cargar(archivo);

        assertEquals("Luis", recuperado.getJugador().getNombre());
        assertEquals(1, recuperado.getJugador().getMovimientos());
        assertEquals(EstadoJuego.EN_CURSO, recuperado.getEstado());
        assertTrue(recuperado.getTablero().getCasilla(1, 1).estaDescubierta());
        assertTrue(recuperado.getTablero().getCasilla(2, 0).estaMarcada());
        assertTrue(recuperado.getTablero().getCasilla(0, 0).esMina());
    }

    @Test
    void cargarUnArchivoInexistenteLanzaExcepcion() {
        assertThrows(PersistenciaException.class, () -> almacenamiento.cargar(carpeta.resolve("no-existe.dat")));
    }

    @Test
    void cargarUnArchivoDanadoLanzaExcepcion() throws Exception {
        Path archivo = carpeta.resolve("danado.dat");
        Files.writeString(archivo, "esto no es una partida serializada");
        assertThrows(PersistenciaException.class, () -> almacenamiento.cargar(archivo));
    }
}
