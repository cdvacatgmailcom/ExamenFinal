package ec.ups.buscaminas.modelo;

import java.io.Serializable;

/** Jugador de la partida. */
public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private int movimientos;

    public Jugador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del jugador no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void registrarMovimiento() {
        movimientos++;
    }

    public String getNombre() {
        return nombre;
    }

    public int getMovimientos() {
        return movimientos;
    }
}
