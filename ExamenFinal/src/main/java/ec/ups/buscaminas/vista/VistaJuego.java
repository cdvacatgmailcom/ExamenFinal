package ec.ups.buscaminas.vista;

import ec.ups.buscaminas.modelo.Juego;

/** Contrato de una vista gráfica: el controlador solo depende de esta interfaz, no de Swing. */
public interface VistaJuego {

    void setAcciones(AccionesJuego acciones);

    /** Redibuja tablero y resumen según el estado actual del juego. */
    void mostrarJuego(Juego juego);

    void mostrarMensaje(String mensaje);

    void mostrarError(String mensaje);

    void mostrarResultado(Juego juego);

    /** @return el nombre escrito, o {@code null} si el usuario cancela. */
    String pedirNombre(String sugerido);

    boolean confirmar(String pregunta);
}
