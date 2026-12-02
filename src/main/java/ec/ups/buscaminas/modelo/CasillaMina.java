package ec.ups.buscaminas.modelo;

/** Casilla que contiene una mina. */
public class CasillaMina extends Casilla {
    private static final long serialVersionUID = 1L;

    public CasillaMina(int fila, int columna) {
        super(fila, columna, 0);
    }

    @Override
    public boolean esMina() {
        return true;
    }

    @Override
    public String simboloDescubierto() {
        return "X";
    }
}
