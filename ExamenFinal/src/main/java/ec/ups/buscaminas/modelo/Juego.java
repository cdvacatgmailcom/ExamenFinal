package ec.ups.buscaminas.modelo;

import java.io.Serializable;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;

/** Reglas de la partida: coordina jugador, tablero y estado (victoria/derrota). */
public class Juego implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Jugador jugador;
    private final Tablero tablero;
    private EstadoJuego estado = EstadoJuego.EN_CURSO;

    public Juego(Jugador jugador, Tablero tablero) {
        this.jugador = jugador;
        this.tablero = tablero;
    }

    public void descubrir(int fila, int columna) throws CasillaYaDescubiertaException, CasillaMarcadaException {
        verificarEnCurso();
        tablero.descubrir(fila, columna);
        jugador.registrarMovimiento();
        if (tablero.getCasilla(fila, columna).esMina()) {
            estado = EstadoJuego.DERROTA;
            tablero.revelarMinas();
        } else if (tablero.getCasillasSegurasRestantes() == 0) {
            estado = EstadoJuego.VICTORIA;
        }
    }

    public void alternarMarca(int fila, int columna) throws CasillaYaDescubiertaException {
        verificarEnCurso();
        tablero.alternarMarca(fila, columna);
    }

    private void verificarEnCurso() {
        if (estado != EstadoJuego.EN_CURSO) {
            throw new IllegalStateException("La partida ya terminó.");
        }
    }

    public boolean estaEnCurso() {
        return estado == EstadoJuego.EN_CURSO;
    }

    public EstadoJuego getEstado() {
        return estado;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public Tablero getTablero() {
        return tablero;
    }
}
