package ec.ups.buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JuegoTest {
    private Juego juego;

    @BeforeEach
    void preparar() {
        Tablero tablero = Tablero.conMinasEn(3, new int[][] { { 0, 0 } });
        juego = new Juego(new Jugador("Ana"), tablero);
    }

    @Test
    void laPartidaIniciaEnCurso() {
        assertEquals(EstadoJuego.EN_CURSO, juego.getEstado());
        assertTrue(juego.estaEnCurso());
    }

    @Test
    void descubrirUnaMinaProvocaDerrotaYMuestraLasMinas() throws Exception {
        juego.descubrir(0, 0);
        assertEquals(EstadoJuego.DERROTA, juego.getEstado());
        assertTrue(juego.getTablero().getCasilla(0, 0).estaDescubierta());
    }

    @Test
    void descubrirTodasLasSegurasProvocaVictoria() throws Exception {
        juego.descubrir(2, 2); // expansión descubre las 8 casillas seguras
        assertEquals(EstadoJuego.VICTORIA, juego.getEstado());
    }

    @Test
    void noSePuedeJugarDespuesDeTerminar() throws Exception {
        juego.descubrir(0, 0);
        assertThrows(IllegalStateException.class, () -> juego.descubrir(2, 2));
        assertThrows(IllegalStateException.class, () -> juego.alternarMarca(2, 2));
    }

    @Test
    void cadaJugadaDescubiertaSumaUnMovimiento() throws Exception {
        juego.descubrir(1, 1);
        juego.descubrir(0, 1);
        assertEquals(2, juego.getJugador().getMovimientos());
    }

    @Test
    void jugadorConNombreVacioEsInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new Jugador("  "));
    }
}
