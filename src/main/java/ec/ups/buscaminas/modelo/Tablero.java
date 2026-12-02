package ec.ups.buscaminas.modelo;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import ec.ups.buscaminas.excepciones.CasillaMarcadaException;
import ec.ups.buscaminas.excepciones.CasillaYaDescubiertaException;
import ec.ups.buscaminas.excepciones.CoordenadaInvalidaException;

/** Matriz de casillas. Contiene la lógica de colocación de minas, conteo y expansión. */
public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int TAMANO_POR_DEFECTO = 10;
    public static final int MINAS_POR_DEFECTO = 10;

    private final int tamano;
    private final int totalMinas;
    private final Casilla[][] casillas;

    /** Crea un tablero con minas en posiciones aleatorias. */
    public Tablero(int tamano, int totalMinas, Random random) {
        this(tamano, generarPosiciones(tamano, totalMinas, random));
    }

    private Tablero(int tamano, Set<Integer> posicionesMinas) {
        this.tamano = tamano;
        this.totalMinas = posicionesMinas.size();
        this.casillas = new Casilla[tamano][tamano];
        construir(posicionesMinas);
    }

    /** Fábrica para pruebas: coloca las minas exactamente en las posiciones {fila, columna} dadas. */
    public static Tablero conMinasEn(int tamano, int[][] minas) {
        Set<Integer> posiciones = new HashSet<>();
        for (int[] mina : minas) {
            if (mina[0] < 0 || mina[0] >= tamano || mina[1] < 0 || mina[1] >= tamano) {
                throw new IllegalArgumentException("Mina fuera del tablero: " + mina[0] + "," + mina[1]);
            }
            posiciones.add(mina[0] * tamano + mina[1]);
        }
        return new Tablero(tamano, posiciones);
    }

    private static Set<Integer> generarPosiciones(int tamano, int totalMinas, Random random) {
        if (tamano < 2) {
            throw new IllegalArgumentException("El tamaño mínimo del tablero es 2.");
        }
        if (totalMinas < 1 || totalMinas >= tamano * tamano) {
            throw new IllegalArgumentException("La cantidad de minas debe estar entre 1 y " + (tamano * tamano - 1));
        }
        Set<Integer> posiciones = new HashSet<>();
        while (posiciones.size() < totalMinas) {
            posiciones.add(random.nextInt(tamano * tamano));
        }
        return posiciones;
    }

    private void construir(Set<Integer> posicionesMinas) {
        for (int f = 0; f < tamano; f++) {
            for (int c = 0; c < tamano; c++) {
                if (posicionesMinas.contains(f * tamano + c)) {
                    casillas[f][c] = new CasillaMina(f, c);
                } else {
                    casillas[f][c] = new CasillaSegura(f, c, contarAdyacentes(f, c, posicionesMinas));
                }
            }
        }
    }

    private int contarAdyacentes(int fila, int columna, Set<Integer> posicionesMinas) {
        int cantidad = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nf = fila + df;
                int nc = columna + dc;
                boolean esLaMisma = df == 0 && dc == 0;
                if (!esLaMisma && dentro(nf, nc) && posicionesMinas.contains(nf * tamano + nc)) {
                    cantidad++;
                }
            }
        }
        return cantidad;
    }

    private boolean dentro(int fila, int columna) {
        return fila >= 0 && fila < tamano && columna >= 0 && columna < tamano;
    }

    public Casilla getCasilla(int fila, int columna) {
        if (!dentro(fila, columna)) {
            throw new CoordenadaInvalidaException(fila, columna);
        }
        return casillas[fila][columna];
    }

    /** Descubre una casilla; si no tiene minas alrededor expande a las vecinas vacías. */
    public void descubrir(int fila, int columna) throws CasillaYaDescubiertaException, CasillaMarcadaException {
        Casilla inicial = getCasilla(fila, columna);
        inicial.descubrir();
        if (!inicial.esMina() && inicial.getMinasAdyacentes() == 0) {
            expandir(inicial);
        }
    }

    private void expandir(Casilla origen) {
        Deque<Casilla> pendientes = new ArrayDeque<>();
        pendientes.push(origen);
        while (!pendientes.isEmpty()) {
            Casilla actual = pendientes.pop();
            for (Casilla vecina : vecinas(actual)) {
                if (!vecina.estaDescubierta() && !vecina.estaMarcada() && !vecina.esMina()) {
                    vecina.revelar();
                    if (vecina.getMinasAdyacentes() == 0) {
                        pendientes.push(vecina);
                    }
                }
            }
        }
    }

    private List<Casilla> vecinas(Casilla casilla) {
        List<Casilla> vecinas = new ArrayList<>();
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nf = casilla.getFila() + df;
                int nc = casilla.getColumna() + dc;
                if (!(df == 0 && dc == 0) && dentro(nf, nc)) {
                    vecinas.add(casillas[nf][nc]);
                }
            }
        }
        return vecinas;
    }

    public void alternarMarca(int fila, int columna) throws CasillaYaDescubiertaException {
        getCasilla(fila, columna).alternarMarca();
    }

    /** Muestra todas las minas (se usa al perder). */
    public void revelarMinas() {
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla.esMina()) {
                    casilla.revelar();
                }
            }
        }
    }

    public int getCasillasSegurasRestantes() {
        int restantes = 0;
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (!casilla.esMina() && !casilla.estaDescubierta()) {
                    restantes++;
                }
            }
        }
        return restantes;
    }

    public int contarMarcadas() {
        int marcadas = 0;
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla.estaMarcada()) {
                    marcadas++;
                }
            }
        }
        return marcadas;
    }

    public int getTamano() {
        return tamano;
    }

    public int getTotalMinas() {
        return totalMinas;
    }
}
