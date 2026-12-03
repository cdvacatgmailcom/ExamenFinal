package ec.ups.buscaminas.controlador;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.Scanner;

import org.junit.jupiter.api.Test;

import ec.ups.buscaminas.persistencia.AlmacenamientoBinario;
import ec.ups.buscaminas.vista.VistaConsola;

class ControladorJuegoTest {

    private ControladorJuego crear() {
        VistaConsola vista = new VistaConsola(new Scanner("Ana\n"));
        return new ControladorJuego(vista, new AlmacenamientoBinario(), Path.of("no-usado.dat"));
    }

    @Test
    void salirDevuelveFalse() {
        assertFalse(crear().procesar("s"));
    }

    @Test
    void unaEntradaInvalidaNoRompeElJuego() {
        // Sin partida iniciada solo probamos comandos que fallan antes de tocar el modelo.
        assertTrue(crear().procesar("???"));
        assertTrue(crear().procesar("Z99"));
    }
}
