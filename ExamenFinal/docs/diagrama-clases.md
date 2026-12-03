# Diagrama de clases (UML)

Se ve en VS Code con la extensión *Markdown Preview Mermaid Support*, o en https://mermaid.live
(desde allí puede exportarlo como imagen para el informe).

```mermaid
classDiagram
    direction LR

    class Descubrible {
        <<interface>>
        +descubrir()
        +estaDescubierta() boolean
    }
    class Casilla {
        <<abstract>>
        -int fila
        -int columna
        -int minasAdyacentes
        -boolean descubierta
        -boolean marcada
        +esMina()* boolean
        +simboloDescubierto()* String
        +descubrir()
        +alternarMarca()
    }
    class CasillaMina {
        +esMina() boolean
        +simboloDescubierto() String
    }
    class CasillaSegura {
        +esMina() boolean
        +simboloDescubierto() String
    }
    class Tablero {
        -int tamano
        -int totalMinas
        -Casilla[][] casillas
        +descubrir(fila, columna)
        +alternarMarca(fila, columna)
        +revelarMinas()
        +getCasillasSegurasRestantes() int
    }
    class Jugador {
        -String nombre
        -int movimientos
        +registrarMovimiento()
    }
    class Juego {
        -EstadoJuego estado
        +descubrir(fila, columna)
        +alternarMarca(fila, columna)
    }
    class EstadoJuego {
        <<enumeration>>
        EN_CURSO
        VICTORIA
        DERROTA
    }
    class Almacenamiento {
        <<interface>>
        +guardar(Juego, Path)
        +cargar(Path) Juego
    }
    class AlmacenamientoBinario
    class VistaConsola {
        +mostrarTablero(Tablero)
        +pedirComando() String
    }
    class ControladorJuego {
        +iniciar()
        ~procesar(String) boolean
    }
    class VistaJuego {
        <<interface>>
        +mostrarJuego(Juego)
        +mostrarResultado(Juego)
        +pedirNombre(String) String
    }
    class AccionesJuego {
        <<interface>>
        +descubrir(fila, columna)
        +alternarMarca(fila, columna)
        +nuevaPartida()
        +guardarPartida()
        +cargarPartida()
    }
    class VentanaJuego {
        <<Swing JFrame>>
    }
    class ControladorGrafico {
        +iniciar()
    }
    class Coordenada {
        <<record>>
        +desde(String) Coordenada
    }

    Descubrible <|.. Casilla
    Casilla <|-- CasillaMina
    Casilla <|-- CasillaSegura
    Tablero "1" *-- "100" Casilla
    Juego "1" *-- "1" Tablero
    Juego "1" o-- "1" Jugador
    Juego --> EstadoJuego
    Almacenamiento <|.. AlmacenamientoBinario
    ControladorJuego --> Juego
    ControladorJuego --> VistaConsola
    ControladorJuego --> Almacenamiento
    ControladorJuego ..> Coordenada
    VistaJuego <|.. VentanaJuego
    AccionesJuego <|.. ControladorGrafico
    ControladorGrafico --> VistaJuego
    ControladorGrafico --> Juego
    ControladorGrafico --> Almacenamiento
    VentanaJuego --> AccionesJuego
    VistaConsola ..> Tablero
```
