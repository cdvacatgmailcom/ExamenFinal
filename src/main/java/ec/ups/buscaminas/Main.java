package ec.ups.buscaminas;

import java.nio.file.Path;
import java.util.Scanner;

import ec.ups.buscaminas.controlador.ControladorJuego;
import ec.ups.buscaminas.persistencia.AlmacenamientoBinario;
import ec.ups.buscaminas.vista.VistaConsola;

/** Punto de entrada: ensambla vista, persistencia y controlador. */
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new ControladorJuego(new VistaConsola(scanner), new AlmacenamientoBinario(), Path.of("partida.dat"))
                    .iniciar();
        }
    }
}
