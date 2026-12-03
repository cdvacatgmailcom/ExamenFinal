package ec.ups.buscaminas.controlador;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.InputMismatchException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class CoordenadaTest {

    @Test
    void convierteLetraYNumeroAIndices() {
        assertEquals(new Coordenada(0, 4), Coordenada.desde("A5"));
        assertEquals(new Coordenada(9, 9), Coordenada.desde("J10"));
    }

    @Test
    void aceptaMinusculasYEspacios() {
        assertEquals(new Coordenada(2, 0), Coordenada.desde("  c1 "));
    }

    @ParameterizedTest
    @ValueSource(strings = { "", "K1", "A0", "A11", "5A", "AA", "hola", "A-1" })
    void rechazaEntradasInvalidas(String entrada) {
        assertThrows(InputMismatchException.class, () -> Coordenada.desde(entrada));
    }
}
