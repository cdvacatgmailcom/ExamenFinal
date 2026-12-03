package ec.ups.buscaminas.modelo;

/** Casilla sin mina. Muestra "V" si no hay minas alrededor o el número de minas adyacentes. */
public class CasillaSegura extends Casilla {
    private static final long serialVersionUID = 1L;

    public CasillaSegura(int fila, int columna, int minasAdyacentes) {
        super(fila, columna, minasAdyacentes);
    }

    @Override
    public boolean esMina() {
        return false;
    }

    @Override
    public String simboloDescubierto() {
        return getMinasAdyacentes() == 0 ? "V" : String.valueOf(getMinasAdyacentes());
    }
}
