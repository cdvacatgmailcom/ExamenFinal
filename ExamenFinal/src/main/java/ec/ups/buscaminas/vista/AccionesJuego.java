package ec.ups.buscaminas.vista;

/** Acciones que la vista gráfica delega en el controlador (evita que la vista conozca las reglas). */
public interface AccionesJuego {

    void descubrir(int fila, int columna);

    void alternarMarca(int fila, int columna);

    void nuevaPartida();

    void guardarPartida();

    void cargarPartida();
}
