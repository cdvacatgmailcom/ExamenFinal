# Informe Final – Buscaminas en consola
**Asignatura:** Programación Orientada a Objetos – Universidad Politécnica Salesiana
**Integrantes:** (nombres)
**Repositorio GitHub:** (pegar enlace)

## 1. Introducción
Objetivo del proyecto y breve descripción del juego (10x10, 10 minas, comandos).

## 2. Criterios de diseño
- Patrón MVC: `modelo` (reglas), `vista` (consola), `controlador` (comandos).
- Herencia y polimorfismo: `Casilla` abstracta con `CasillaMina` y `CasillaSegura`.
- Interfaces: `Descubrible`, `Almacenamiento`.
- Paquetes y asociaciones: `Tablero` compone 100 `Casilla`; `Juego` agrupa `Tablero` y `Jugador`.
- Técnica de código limpio elegida: KISS (explicar con 2 ejemplos reales del código).

## 3. Diagrama de clases
(Insertar imagen exportada desde docs/diagrama-clases.md)

## 4. Lógica del juego
Colocación aleatoria de minas, conteo de adyacentes (8 direcciones), expansión de casillas vacías
(recorrido con pila, `Tablero.expandir`), marcado de casillas, condiciones de victoria y derrota.

## 5. Manejo de excepciones
Tabla: excepción | cuándo se lanza | dónde se captura.
`InputMismatchException`, `ArrayIndexOutOfBoundsException`, `CasillaYaDescubiertaException`,
`CasillaMarcadaException`, `CoordenadaInvalidaException`, `PersistenciaException`.

## 6. Persistencia
Serialización binaria de `Juego` (`AlmacenamientoBinario`), comandos `G` y `C`, manejo de archivo inexistente o dañado.

## 7. Pruebas unitarias y TDD
Ciclo rojo-verde-refactor aplicado. Listar clases de prueba, cantidad de pruebas y captura de `mvn test`.
Indicar los commits donde se ve primero la prueba y luego la implementación.

## 8. Uso de GitHub
Tabla: integrante | commits | fechas. README, ramas, mensajes de commit.

## 9. Conclusiones

## 10. Capturas de ejecución
