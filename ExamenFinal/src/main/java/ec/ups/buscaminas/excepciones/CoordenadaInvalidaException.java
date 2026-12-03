package ec.ups.buscaminas.excepciones;

/** Se lanza cuando una coordenada queda fuera del tablero (excepción no verificada). */
public class CoordenadaInvalidaException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public CoordenadaInvalidaException(int fila, int columna) {
        super("La coordenada (fila " + fila + ", columna " + columna + ") está fuera del tablero.");
    }
}
