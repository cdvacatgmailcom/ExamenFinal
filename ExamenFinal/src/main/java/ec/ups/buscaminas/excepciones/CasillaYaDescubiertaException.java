package ec.ups.buscaminas.excepciones;

/** Se lanza cuando se intenta descubrir (o marcar) una casilla que ya fue descubierta. */
public class CasillaYaDescubiertaException extends Exception {
    private static final long serialVersionUID = 1L;

    public CasillaYaDescubiertaException(int fila, int columna) {
        super("La casilla " + (char) ('A' + fila) + (columna + 1) + " ya fue descubierta.");
    }
}
