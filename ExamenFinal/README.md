# Buscaminas (Java) – consola e interfaz gráfica

Examen práctico de Programación Orientada a Objetos – Universidad Politécnica Salesiana.
Buscaminas con tablero 10x10 y 10 minas aleatorias, con dos vistas sobre el mismo modelo: **interfaz gráfica (Swing)** y **consola**.

## Requisitos
- JDK 17 o superior
- Maven 3.8+ (o la extensión **Extension Pack for Java** de VS Code, que lo incluye)
- Visual Studio Code

## Instalación y ejecución en VS Code
1. `git clone <URL-DEL-REPOSITORIO>` y abrir la carpeta `buscaminas` en VS Code (*File > Open Folder*).
2. Instalar la extensión **Extension Pack for Java** y esperar a que termine de importar el proyecto Maven.
3. Abrir `src/main/java/ec/ups/buscaminas/Main.java` y pulsar **Run** (o `F5`). Por defecto abre la **interfaz gráfica**.
   Para la versión de consola elegir la configuración *Buscaminas (consola)* en *Run and Debug*.
4. Por terminal: `mvn package` y luego `java -jar target/buscaminas-1.0.0.jar` (gráfica) o
   `java -jar target/buscaminas-1.0.0.jar --consola`. Si el equipo no tiene entorno gráfico, se usa la consola automáticamente.

## Ejecución en Eclipse
Requisito: Eclipse con un **JDK 17 o superior** (*Window > Preferences > Java > Installed JREs*).

**Opción A (recomendada, no necesita Maven):** el proyecto incluye `.project` y `.classpath`.
1. Descomprimir el zip. La carpeta que contiene `.project` y `pom.xml` es la del proyecto.
2. *File > Import > General > Existing Projects into Workspace* > *Browse* > elegir esa carpeta > *Finish*.
3. Clic derecho en `Main.java` > *Run As > Java Application* (abre la interfaz gráfica).
4. Para la consola: *Run > Run Configurations… > Java Application > Main > Arguments* y escribir `--consola` en *Program arguments*. Los comandos se escriben en la vista *Console*.
5. Pruebas: clic derecho en `src/test/java` > *Run As > JUnit Test*.

**Opción B (Maven):** borrar `.project` y `.classpath`, luego *File > Import > Maven > Existing Maven Projects*.

## Pruebas unitarias
- Eclipse: *Run As > JUnit Test*. VS Code: panel **Testing** (icono del matraz). Terminal: `mvn test`.

## Interfaz gráfica
| Acción | Cómo |
|---|---|
| Descubrir casilla | Clic izquierdo |
| Marcar / desmarcar como posible mina | Clic derecho |
| Nueva partida / Guardar / Cargar / Salir | Menú **Partida** (`Ctrl+N`, `Ctrl+S`, `Ctrl+O`, `Ctrl+Q`) |

La barra superior muestra jugador, movimientos y minas restantes (minas totales menos marcas). Los avisos (casilla marcada, error al guardar, etc.) salen en la barra inferior. Al ganar o perder se muestra el resultado y se ofrece jugar otra partida. La partida se guarda en `partida.dat`, el mismo archivo que usa la consola.

## Cómo se juega en consola (`--consola`)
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
├── vista         VistaConsola, VentanaJuego (Swing), VistaJuego y AccionesJuego (interfaces)
├── controlador   ControladorJuego (consola), ControladorGrafico (Swing), Coordenada
├── persistencia  Almacenamiento (interfaz), AlmacenamientoBinario (serialización)
├── excepciones   CasillaYaDescubiertaException, CasillaMarcadaException, CoordenadaInvalidaException, PersistenciaException
└── Main
```
Diagrama de clases UML: [docs/diagrama-clases.md](docs/diagrama-clases.md).

## Conceptos aplicados
- **Encapsulamiento**: atributos privados con acceso por métodos.
- **Herencia y polimorfismo**: `Casilla` → `CasillaMina` / `CasillaSegura` (`esMina()`, `simboloDescubierto()`).
- **Interfaces**: `Descubrible`, `Almacenamiento`, `VistaJuego`, `AccionesJuego` (la vista gráfica y su controlador solo se conocen por estas interfaces).
- **Excepciones**: `InputMismatchException`, `ArrayIndexOutOfBoundsException` y excepciones propias.
- **Persistencia**: serialización binaria del `Juego` completo.
- **Código limpio**: técnica **KISS** (métodos cortos, una responsabilidad por clase, sin abstracciones innecesarias).
- **TDD**: pruebas JUnit 5 en `src/test/java`.

## Equipo
| Integrante | Responsabilidad |
|---|---|
| (nombre 1) | Modelo: `Casilla`, subclases, `Tablero` |
| (nombre 2) | Reglas: `Juego`, `Jugador`, `EstadoJuego` + pruebas |
| (nombre 3) | Vista y controlador, `Coordenada` |
| (nombre 4) | Persistencia, excepciones, documentación e informe |
