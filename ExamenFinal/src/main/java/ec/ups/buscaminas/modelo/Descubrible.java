package ec.ups.buscaminas.modelo;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;

/** Contrato común de los elementos del tablero que pueden descubrirse. */
public interface Descubrible {

    void descubrir() throws CasillaYaDescubiertaException, CasillaMarcadaException;

    boolean estaDescubierta();
}
