# TP Final – Sistema de gestión de personal y armamento policial
Curso de Java Inicial · Tecno3F · Municipalidad de Tres de Febrero

## Estructura
- `src/EstadoArma.java` – enum (NUEVA, EN_MANTENIMIENTO, EN_USO)
- `src/Policia.java` – nombre, apellido, legajo, escuadrón y una única arma
- `src/Arma.java` – clase abstracta (`estaEnCondiciones()` implementado una sola vez)
- `src/ArmaCorta.java` – hereda de Arma, `puedeDispararAMasDe200m()`
- `src/ArmaLarga.java` – hereda de Arma, valida nivel 1–5, implementa `Comparable<ArmaLarga>`
- `src/Escuadron.java` – policías y armas, `cantidadIntegrantes()`, `listarArmas()`, `cantidadArmasEnCondiciones()`
- `src/Main.java` – prueba de todas las funcionalidades y casos de error

## Decisión sobre asignaciones (Paso 7)
`Policia.asignarArma(arma)` actualiza ambos lados de la relación y **rechaza** la asignación
(lanza `IllegalStateException`) si el policía ya tiene un arma o si el arma ya tiene un policía.
`Escuadron.agregarPolicia(p)` rechaza a un policía que ya pertenece a un escuadrón.

## Compilar y ejecutar
```
javac -d out src/*.java
java -cp out Main
```
