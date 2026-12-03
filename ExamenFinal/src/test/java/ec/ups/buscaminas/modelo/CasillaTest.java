package ec.ups.buscaminas.modelo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;

class CasillaTest {

    @Test
    void minaMuestraX() throws Exception {
        Casilla casilla = new CasillaMina(0, 0);
        casilla.descubrir();
        assertTrue(casilla.esMina());
        assertEquals("X", casilla.simboloDescubierto());
    }

    @Test
    void casillaSeguraSinMinasCercanasMuestraV() {
        assertEquals("V", new CasillaSegura(0, 0, 0).simboloDescubierto());
    }

    @Test
    void casillaSeguraConMinasCercanasMuestraElNumero() {
        assertEquals("3", new CasillaSegura(0, 0, 3).simboloDescubierto());
    }

    @Test
    void descubrirDosVecesLanzaExcepcion() throws Exception {
        Casilla casilla = new CasillaSegura(1, 1, 1);
        casilla.descubrir();
        assertThrows(CasillaYaDescubiertaException.class, casilla::descubrir);
    }

    @Test
    void noSePuedeDescubrirUnaCasillaMarcada() throws Exception {
        Casilla casilla = new CasillaSegura(1, 1, 1);
        casilla.alternarMarca();
        assertTrue(casilla.estaMarcada());
        assertThrows(CasillaMarcadaException.class, casilla::descubrir);
        assertFalse(casilla.estaDescubierta());
    }

    @Test
    void marcaSeAlternaYNoAplicaAUnaDescubierta() throws Exception {
        Casilla casilla = new CasillaSegura(1, 1, 1);
        casilla.alternarMarca();
        casilla.alternarMarca();
        assertFalse(casilla.estaMarcada());
        casilla.descubrir();
        assertThrows(CasillaYaDescubiertaException.class, casilla::alternarMarca);
    }
}
