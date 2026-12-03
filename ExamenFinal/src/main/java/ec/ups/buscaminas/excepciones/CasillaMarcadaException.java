package ec.ups.buscaminas.excepciones;

/** Se lanza cuando se intenta descubrir una casilla marcada como posible mina. */
public class CasillaMarcadaException extends Exception {
    private static final long serialVersionUID = 1L;

    public CasillaMarcadaException(int fila, int columna) {
        super("La casilla " + (char) ('A' + fila) + (columna + 1)
                + " está marcada. Quite la marca (M " + (char) ('A' + fila) + (columna + 1) + ") para descubrirla.");
    }
}
