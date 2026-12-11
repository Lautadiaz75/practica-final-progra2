# Simulacro de final 2

**Tiempo: 90 minutos.** Cronometralo. Mismas reglas que el simulacro 1.

> Respetá **exactamente** los nombres de clases y métodos: el corrector los usa.
> Tus clases nuevas van en `Practica/src/simulacro2/`.

---

## Ejercicio 1: Más consultas sobre el ABB

En el `arbolBB` de la cátedra, agregá **en forma recursiva**:

- `int contarEnNivel(int k)`: cuántos nodos hay en el nivel k (la raíz es el nivel 0). 0 si no hay ninguno.
- `LinkedList<E> camino(E x)`: lista con los elementos desde la raíz hasta x (inclusive). Error si x no está.
- `E kEsimo(int k)`: el k-ésimo **menor** elemento (`kEsimo(1)` es el mínimo). Error si k < 1 o k > cantidad de elementos.

Con el árbol del parcial (20, 16, 64, 6, 18, 37, 78, 17, 50, 98, 60):
`contarEnNivel(2) = 4`, `contarEnNivel(4) = 1`, `camino(60) = [20, 64, 37, 50, 60]`, `kEsimo(1) = 6`, `kEsimo(5) = 20`.

Comentá el **orden en el peor caso** de cada método, distinguiendo árbol balanceado de degenerado. Programa de prueba con casos de error.

## Ejercicio 2: Conjunto sobre AVL

Implementá `ConjuntoAVL<E extends Comparable<E>>` usando **internamente el AVL de la cátedra**. Podés agregarle al AVL los métodos que necesites, pero no reemplazarlo:

- `boolean agregar(E x)`: false si ya estaba.
- `boolean sacar(E x)`: false si no estaba.
- `boolean pertenece(E x)`, `int cantidad()`.
- `LinkedList<E> elementos()`: los elementos de menor a mayor (lista nueva).
- `ConjuntoAVL<E> union(ConjuntoAVL<E> otro)` y `ConjuntoAVL<E> interseccion(ConjuntoAVL<E> otro)`: devuelven un conjunto **nuevo**, sin modificar ninguno de los dos.

Comentá el orden de `agregar`, `pertenece` y `union`. ¿Qué cambiaría si en vez del AVL usaras el ABB?

## Ejercicio 3: TDA Mapa de subte

Desarrollá `MapaSubte<E>` (E = estación) usando internamente el **grafo de la cátedra** (sos usuario de `GrafoTDA`). Cada conexión entre estaciones es **en los dos sentidos** y tiene una duración en minutos.

- `void agregarEstacion(E e)`: error si ya existe.
- `void conectar(E a, E b, int minutos)`: error si alguna no existe, si a = b, si minutos ≤ 0 o si ya están conectadas.
- `int tiempoDirecto(E a, E b)`: minutos del tramo directo. Error si no están conectadas directamente.
- `E masCercana(E a)`: la estación conectada a `a` con menos minutos (null si no tiene conexiones). Error si a no existe.
- `LinkedList<E> alcanzablesEnParadas(E a, int k)`: las estaciones a las que se llega desde `a` recorriendo **como mucho k tramos** (sin incluir a `a`).
- `int cantidadEstaciones()`.

Ejemplo: Retiro–Centro 4', Centro–Once 3', Centro–Lima 2', Lima–Congreso 5', Once–Congreso 1', Congreso–Boedo 6'; Isla sin conexiones.
`masCercana(Centro) = Lima`, `alcanzablesEnParadas(Retiro, 2) = [Centro, Once, Lima]`, `alcanzablesEnParadas(Retiro, 3)` agrega Congreso, `tiempoDirecto(Retiro, Boedo)` → error.

Requisitos: estructuras de la cátedra, genéricos, excepciones, no exponer el grafo y programa de prueba.

---

### Al terminar

Copiá `correctores_simulacros/CorregirSimulacro2.java` a `Practica/src/simulacro2/`, corrélo y después compará con `Soluciones/`.
