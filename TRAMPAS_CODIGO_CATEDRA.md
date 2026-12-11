# Trampas del código de ayuda 2026

Todo lo de esta lista **lo probé corriendo el código** que dio el profe para los parciales 2026. Hay dos cosas para sacar de acá:

1. Si en el final algo "explota" y tu código está bien, fijate si no es esto.
2. Un ejercicio clásico de final es **"encuentre y corrija el error en el método X"**. Estos son candidatos.

> ⚠️ El código de ayuda **2026** NO es igual al de 2025 (que es el que tiene tu carpeta `progra2-tpos-main/practica-2do-parcial`).
> Cambió el **AVL** (ahora usa dummies y `insertar / eliminar / pertenece`, no `insert / delete / exists`) y el `eliminarMinimo` del ABB.
> Practicá con el de 2026, que es el que está en `Practica/src`.

---

## Lista (`List/LinkedList`)

| Método | Qué pasa | Ejemplo |
|---|---|---|
| `remove(x)` | **NullPointerException** si x es el **primero** (hace `removeFirst()` y sigue de largo) o si x **no está**. | `[1,2,3].remove(1)` → NPE |
| `removeAll(x)` | Usa el `remove` roto: no borra todas. | `[2,1,1].removeAll(1)` → queda `[2,1]` |
| `removeAt(pos)` | Borra la posición **pos+1** cuando pos = 0. Con un solo elemento → NPE. Chequea `pos > size` en vez de `pos >= size`. | `[1,2,3].removeAt(0)` → `[1,3]` |
| `elementAt(pos)` | `elementAt(size)` → NPE (mismo chequeo mal). | |
| `toString()` | Con la lista **vacía** → `StringIndexOutOfBoundsException`. | |
| `addLast(x)` | Es **O(n)**: la lista no tiene `tail`, recorre todo. Si lo usás n veces en un ciclo → O(n²). | |
| La interfaz `List` | No declara `elementAt`, `removeAt`, `removeAll` ni `toString`. Si declarás la variable como `List<E>` no los ves: usá `LinkedList<E>`. | |
| Cursor | `First()` / `advance()` / `atEnd()` / `getCurrent()`. `advance()` y `getCurrent()` en el final tiran excepción. **Si recorrés la misma lista en dos ciclos anidados, el cursor es uno solo**: se pisa. | |

## Pila y cola

- Hay **dos `MyException` distintas**: `List.MyException` (la usan `LinkedList`, `LinkedStack`, `ArrayStack`) y `queue.MyException` (la usan `LinkedQueue`, `ArrayQueue`, `LinkedPriorityQueue`). Si importás las dos en la misma clase, choca el nombre: usá una con el paquete adelante (`List.MyException`). Para atrapar cualquiera: `catch (RuntimeException e)`.
- El comentario de `Stack.pop()` dice "si está vacía devuelve null". **Mentira: tira excepción.**
- `ArrayQueue`: arreglo de 100 pero entran **99** (dice "llena" cuando `size == length-1`), y **no** se agranda. En cambio `ArrayStack` sí duplica el arreglo.
- `LinkedQueue.enqueue` es O(1) porque sí tiene `tail`.

## Cola con prioridad (`priorityQueue/LinkedPriorityQueue`)

- **Menor clave = más prioridad** (`removeMin`).
- Inserta ordenado (O(n)) y saca de la cabeza (O(1)).
- A igual clave es **FIFO** (estable): inserta *detrás* de los iguales. Probado: insert (2,a) (1,b) (2,c) (1,d) → sale `b d a c`.
- No tiene forma de recorrerla: para contar o buscar algo, hay que vaciarla en otra y reconstruirla.

## ABB (`abb/arbolBB`)

| Qué | Qué pasa |
|---|---|
| `eliminar(x)` con x = **raíz con un solo hijo** | **NullPointerException** (`p.getPadre()` es null). |
| `eliminar(x)` con **dos hijos** cuando el hijo derecho de x **no tiene hijo izquierdo** pero sí derecho | **Rompe el árbol**: `eliminarMinimo` engancha al hijo como *izquierdo* del padre y pisa todo el subárbol izquierdo. Ejemplo: insertar 20, 10, 5, 64, 78 y `eliminar(20)` → se pierden el 10 y el 5. |
| `eliminar(x)` si x no está | Devuelve `null` (no tira excepción). |
| `insertar(x)` repetido | No hace nada y no avisa. |
| `toString()` | Es **pre-order** con paréntesis: `(20(16(6)(18(17)))(64...))`. |
| Constructor | Pide un `Comparator`: `new arbolBB<Integer>(new DefaultComparator<Integer>())`. **Con `<>` en los dos lados no compila** (Java no puede inferir el tipo). |
| Dummies | Un hijo vacío **no es null**: es un nodo con `getElemento() == null`. El árbol vacío es una raíz dummy. |

## AVL (`avl/AVL`)

- El paquete `avl` **no trae `DefaultComparator`**. Usá `new abb.DefaultComparator<Integer>()` o hacete uno.
- `insertar(x)` repetido **reemplaza el elemento en silencio** y no cambia `size`. Si el enunciado dice "error si ya existe", preguntá `pertenece` antes.
- La interfaz `AVLTDA` **no tiene `size()`**, pero la clase `AVL` sí: declará la variable como `AVL<E>`.
- Altura guardada en el nodo: dummy = 0 y hoja = 1 (cuenta **nodos**, no aristas).
- `eliminar` y las rotaciones funcionan bien (en la versión 2026 están corregidas). Al eliminar elige la rotación mirando el factor de balanceo del hijo, como en la teoría.
- Factor de balanceo = altura(der) − altura(izq).

## Grafos

**`GrafoEst` (matriz):**
- No tiene constructor: **hay que llamar a `inicializarGrafo()`**. Si no, NPE en lo primero que hagas.
- `vertices()` devuelve un arreglo de **100** con `null` al final. Recorré con `i < vs.length && vs[i] != null`.
- Si el vértice no existe, `vert2Indice` no avisa: devuelve `cantNodos`. `existeArista(A, Inexistente)` da `false` sin error.
- **Peso 0 = no hay arista.** No se pueden guardar aristas de peso 0.
- No controla vértices repetidos y tiene un máximo de 100 vértices.

**`GrafoDin` (listas):**
- Con un vértice que **no existe**: `existeArista`, `agregarArista` y `pesoArista` → **NullPointerException**. Validá antes.
- `pesoArista` de una arista que no existe → NPE.
- `eliminarVertice` del **primer** vértice de la lista (el último que agregaste, porque inserta adelante) **no descuenta** el contador: después `vertices()` trae un `null` de más. Probado: agregar A y B, eliminar B → `vertices() = [A, null]`.
- Acepta vértices repetidos.
- Solo guarda aristas **salientes**: para saber las entrantes hay que recorrer todo.

**Los dos:**
- Desde un `main`, `String[] vs = g.vertices();` → **ClassCastException** (el arreglo es un `Object[]`). Usá `Object[]`, o hacé el método genérico `<E>` y usá `E[]`.
- Las precondiciones de la interfaz (∃ vértice, ∄ arista...) **no se verifican**: si el enunciado pide "error si...", lo validás vos.
