# Buscaminas en consola (Java)

Examen práctico de Programación Orientada a Objetos – Universidad Politécnica Salesiana.
Versión en consola del Buscaminas: tablero 10x10 con 10 minas aleatorias.

## Requisitos
- JDK 17 o superior
- Maven 3.8+ (o la extensión **Extension Pack for Java** de VS Code, que lo incluye)
- Visual Studio Code

## Instalación y ejecución en VS Code
1. `git clone <URL-DEL-REPOSITORIO>` y abrir la carpeta `buscaminas` en VS Code (*File > Open Folder*).
2. Instalar la extensión **Extension Pack for Java** y esperar a que termine de importar el proyecto Maven.
3. Abrir `src/main/java/ec/ups/buscaminas/Main.java` y pulsar **Run** (o `F5`).
   El archivo `.vscode/launch.json` ya usa la terminal integrada, necesaria para escribir comandos.
4. Por terminal: `mvn package` y luego `java -jar target/buscaminas-1.0.0.jar`.

## Pruebas unitarias
- Panel **Testing** de VS Code (icono del matraz), o `mvn test`.

## Cómo se juega
| Comando | Acción |
|---|---|
| `A5` | Descubre la casilla de la fila A, columna 5 (filas A-J, columnas 1-10) |
| `M A5` | Marca o desmarca A5 como posible mina |
| `G` | Guarda la partida en `partida.dat` |
| `C` | Carga la partida guardada |
| `S` | Sale |

Símbolos: `#` cubierta, `F` marcada, `V` vacía descubierta, `1-8` minas cercanas, `X` mina.

### Ejemplo de ejecución
```
    1  2  3  4  5  6  7  8  9  10
 A  #  #  #  #  #  #  #  #  #  #
 B  #  #  #  #  #  #  #  #  #  #
 ...
Jugador: Ana | Movimientos: 0 | Minas: 10 | Marcadas: 0

Ingrese comando > E5
    1  2  3  4  5  6  7  8  9  10
 A  #  #  #  #  1  V  V  V  V  V
 ...
```
(Pegar aquí capturas reales de su ejecución.)

## Arquitectura (MVC)
```
ec.ups.buscaminas
├── modelo        Casilla (abstracta), CasillaMina, CasillaSegura, Tablero, Jugador, Juego, EstadoJuego, Descubrible
├── vista         VistaConsola
├── controlador   ControladorJuego, Coordenada
├── persistencia  Almacenamiento (interfaz), AlmacenamientoBinario (serialización)
├── excepciones   CasillaYaDescubiertaException, CasillaMarcadaException, CoordenadaInvalidaException, PersistenciaException
└── Main
```
Diagrama de clases UML: [docs/diagrama-clases.md](docs/diagrama-clases.md).

## Conceptos aplicados
- **Encapsulamiento**: atributos privados con acceso por métodos.
- **Herencia y polimorfismo**: `Casilla` → `CasillaMina` / `CasillaSegura` (`esMina()`, `simboloDescubierto()`).
- **Interfaces**: `Descubrible`, `Almacenamiento`.
- **Excepciones**: `InputMismatchException`, `ArrayIndexOutOfBoundsException` y excepciones propias.
- **Persistencia**: serialización binaria del `Juego` completo.
- **Código limpio**: técnica **KISS** (métodos cortos, una responsabilidad por clase, sin abstracciones innecesarias).
- **TDD**: pruebas JUnit 5 en `src/test/java`.

## Equipo
| Integrante | Responsabilidad |
|---|---|
| Mateo Alexander Molina Cevallos | Modelo: `Casilla`, subclases, `Tablero` |
| Washington Felipe Sislema Quinaluisa | Reglas: `Juego`, `Jugador`, `EstadoJuego` + pruebas |
| Deriam Albán | Vista y controlador, `Coordenada` |
| Carlos Daniel Vaca Tulcán | Persistencia, excepciones, documentación e informe |
