package ec.ups.buscaminas.persistencia;

import java.nio.file.Path;

import ec.ups.buscaminas.excepciones.PersistenciaException;
import ec.ups.buscaminas.modelo.Juego;

/** Contrato para guardar y recuperar partidas. */
public interface Almacenamiento {

    void guardar(Juego juego, Path ruta) throws PersistenciaException;

    Juego cargar(Path ruta) throws PersistenciaException;
}
