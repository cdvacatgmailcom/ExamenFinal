package ec.ups.buscaminas.modelo;

import java.io.Serializable;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;

/**
 * Clase base abstracta de una casilla del tablero.
 * Las subclases {@link CasillaMina} y {@link CasillaSegura} definen, por polimorfismo,
 * si es mina y qué símbolo se muestra al descubrirla.
 */
public abstract class Casilla implements Descubrible, Serializable {
    private static final long serialVersionUID = 1L;

    private final int fila;
    private final int columna;
    private final int minasAdyacentes;
    private boolean descubierta;
    private boolean marcada;

    protected Casilla(int fila, int columna, int minasAdyacentes) {
        this.fila = fila;
        this.columna = columna;
        this.minasAdyacentes = minasAdyacentes;
    }

    public abstract boolean esMina();

    /** Símbolo que se muestra cuando la casilla ya está descubierta. */
    public abstract String simboloDescubierto();

    @Override
    public void descubrir() throws CasillaYaDescubiertaException, CasillaMarcadaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException(fila, columna);
        }
        if (marcada) {
            throw new CasillaMarcadaException(fila, columna);
        }
        descubierta = true;
    }

    /** Descubre sin validaciones (uso interno del paquete: expansión y fin de partida). */
    void revelar() {
        descubierta = true;
        marcada = false;
    }

    /** Coloca o quita la marca de "posible mina". */
    public void alternarMarca() throws CasillaYaDescubiertaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException(fila, columna);
        }
        marcada = !marcada;
    }

    @Override
    public boolean estaDescubierta() {
        return descubierta;
    }

    public boolean estaMarcada() {
        return marcada;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }
}
