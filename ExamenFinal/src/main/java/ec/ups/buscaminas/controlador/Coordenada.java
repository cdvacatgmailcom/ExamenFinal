package ec.ups.buscaminas.controlador;

import java.util.InputMismatchException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Coordenada ya convertida a índices (base 0). Ej.: "A5" -> fila 0, columna 4. */
public record Coordenada(int fila, int columna) {
    private static final Pattern FORMATO = Pattern.compile("^([A-J])(10|[1-9])$");

    public static Coordenada desde(String texto) {
        Matcher m = FORMATO.matcher(texto == null ? "" : texto.trim().toUpperCase());
        if (!m.matches()) {
            throw new InputMismatchException("Entrada inválida. Use una letra A-J y un número 1-10, por ejemplo A5.");
        }
        return new Coordenada(m.group(1).charAt(0) - 'A', Integer.parseInt(m.group(2)) - 1);
    }
}
