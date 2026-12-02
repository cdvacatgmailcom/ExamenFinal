package ec.ups.buscaminas.persistencia;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import ec.ups.buscaminas.excepciones.PersistenciaException;
import ec.ups.buscaminas.modelo.Juego;

/** Guarda el estado completo del juego mediante serialización de objetos (formato binario). */
public class AlmacenamientoBinario implements Almacenamiento {

    @Override
    public void guardar(Juego juego, Path ruta) throws PersistenciaException {
        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(ruta))) {
            salida.writeObject(juego);
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo guardar la partida: " + e.getMessage(), e);
        }
    }

    @Override
    public Juego cargar(Path ruta) throws PersistenciaException {
        if (!Files.exists(ruta)) {
            throw new PersistenciaException("No existe una partida guardada en " + ruta);
        }
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(ruta))) {
            return (Juego) entrada.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new PersistenciaException("El archivo de partida está dañado o no es válido.", e);
        }
    }
}
