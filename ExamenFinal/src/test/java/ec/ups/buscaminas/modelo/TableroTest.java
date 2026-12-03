package ec.ups.buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import ec.ups.buscaminas.excepciones.CoordenadaInvalidaException;

class TableroTest {

    /** Tablero 3x3 con una única mina en la esquina (0,0). */
    private Tablero tableroConMinaEnEsquina() {
        return Tablero.conMinasEn(3, new int[][] { { 0, 0 } });
    }

    @Test
    void tableroAleatorioTieneLaCantidadDeMinasIndicada() {
        Tablero tablero = new Tablero(10, 10, new Random(42));
        int minas = 0;
        for (int f = 0; f < 10; f++) {
            for (int c = 0; c < 10; c++) {
                if (tablero.getCasilla(f, c).esMina()) {
                    minas++;
                }
            }
        }
        assertEquals(10, minas);
        assertEquals(10, tablero.getTotalMinas());
    }

    @Test
    void cantidadDeMinasInvalidaLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> new Tablero(2, 4, new Random()));
        assertThrows(IllegalArgumentException.class, () -> new Tablero(5, 0, new Random()));
    }

    @Test
    void cuentaCorrectamenteLasMinasAdyacentes() {
        Tablero tablero = tableroConMinaEnEsquina();
        assertEquals(1, tablero.getCasilla(0, 1).getMinasAdyacentes());
        assertEquals(1, tablero.getCasilla(1, 0).getMinasAdyacentes());
        assertEquals(1, tablero.getCasilla(1, 1).getMinasAdyacentes()); // diagonal
        assertEquals(0, tablero.getCasilla(2, 2).getMinasAdyacentes());
    }

    @Test
    void descubrirUnaCasillaConNumeroNoExpande() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.descubrir(1, 1);
        assertTrue(tablero.getCasilla(1, 1).estaDescubierta());
        assertFalse(tablero.getCasilla(2, 2).estaDescubierta());
        assertEquals(7, tablero.getCasillasSegurasRestantes());
    }

    @Test
    void descubrirUnaCasillaVaciaExpandeHastaLosNumeros() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.descubrir(2, 2);
        assertEquals(0, tablero.getCasillasSegurasRestantes());
        assertFalse(tablero.getCasilla(0, 0).estaDescubierta()); // la mina sigue oculta
    }

    @Test
    void laExpansionRespetaLasCasillasMarcadas() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.alternarMarca(2, 0);
        tablero.descubrir(2, 2);
        assertFalse(tablero.getCasilla(2, 0).estaDescubierta());
        assertEquals(1, tablero.getCasillasSegurasRestantes());
    }

    @Test
    void descubrirDosVecesLaMismaCasillaLanzaExcepcion() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.descubrir(1, 1);
        assertThrows(CasillaYaDescubiertaException.class, () -> tablero.descubrir(1, 1));
    }

    @Test
    void descubrirUnaCasillaMarcadaLanzaExcepcion() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.alternarMarca(2, 2);
        assertThrows(CasillaMarcadaException.class, () -> tablero.descubrir(2, 2));
    }

    @Test
    void marcarUnaCasillaDescubiertaLanzaExcepcion() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.descubrir(1, 1);
        assertThrows(CasillaYaDescubiertaException.class, () -> tablero.alternarMarca(1, 1));
    }

    @Test
    void coordenadaFueraDelTableroLanzaExcepcion() {
        Tablero tablero = tableroConMinaEnEsquina();
        assertThrows(CoordenadaInvalidaException.class, () -> tablero.getCasilla(3, 0));
        assertThrows(CoordenadaInvalidaException.class, () -> tablero.getCasilla(0, -1));
    }

    @Test
    void contarMarcadasReflejaLasMarcasColocadas() throws Exception {
        Tablero tablero = tableroConMinaEnEsquina();
        tablero.alternarMarca(0, 0);
        tablero.alternarMarca(1, 1);
        assertEquals(2, tablero.contarMarcadas());
    }
}
