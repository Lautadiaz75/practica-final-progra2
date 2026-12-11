# Teoría y ejercicios de papel

Para la parte de MS Forms y para los comentarios de complejidad que piden en el código.
**Contestá primero en una hoja, sin mirar**, y después abrí la respuesta (click en "Respuesta").
Los árboles de las respuestas los verifiqué corriendo el código de la cátedra.

Notación de los árboles: `raíz(izquierdo, derecho)`, `-` = vacío. Ej: `20(10, 30(-, 40))`.

---

## A. Órdenes (complejidad)

**A1.** Completá el orden en el peor caso, **para las implementaciones de la cátedra**:

| Operación | Orden |
|---|---|
| `LinkedStack.push` / `pop` | |
| `ArrayStack.push` | |
| `LinkedQueue.enqueue` / `dequeue` | |
| `LinkedList.addFirst` / `addLast` | |
| `LinkedPriorityQueue.insert` / `removeMin` | |
| `arbolBB.pertenece` / `insertar` | |
| `AVL.pertenece` / `insertar` | |
| `GrafoEst.existeArista` | |
| `GrafoDin.existeArista` | |
| Predecesores de v en `GrafoEst` (implementador) | |
| Predecesores de v en `GrafoDin` (implementador) | |
| Predecesores de v como **usuario** (con `existeArista`) | |

<details><summary>Respuesta</summary>

| Operación | Orden | Por qué |
|---|---|---|
| `LinkedStack.push` / `pop` | O(1) | Se trabaja siempre sobre el tope. |
| `ArrayStack.push` | O(1) amortizado; O(n) el push que dispara el resize | `resizeArray` copia todo al duplicar. |
| `LinkedQueue.enqueue` / `dequeue` | O(1) | Tiene `head` y `tail`. |
| `LinkedList.addFirst` / `addLast` | O(1) / **O(n)** | No tiene `tail`: `addLast` recorre todo. |
| `LinkedPriorityQueue.insert` / `removeMin` | O(n) / O(1) | Inserta ordenado; el mínimo está en la cabeza. |
| `arbolBB.pertenece` / `insertar` | O(h): **O(n)** degenerado, O(log n) balanceado | Baja un camino de la raíz a una hoja. |
| `AVL.pertenece` / `insertar` | **O(log n)** siempre | La altura está acotada (≈ 1,44 log n). Las rotaciones son O(1). |
| `GrafoEst.existeArista` | O(n) | `vert2Indice` busca secuencialmente en `etiqs`; el acceso a la matriz es O(1). |
| `GrafoDin.existeArista` | O(n + grado(v)) | Busca el nodo de v y después recorre sus aristas. |
| Predecesores en `GrafoEst` | O(n) | Recorre una columna. |
| Predecesores en `GrafoDin` | O(n + a) | Hay que recorrer **todas** las listas (a = cantidad de aristas). |
| Predecesores como usuario | n llamadas a `existeArista` → O(n²) con la matriz | Como usuario no ves la estructura. |
</details>

**A2.** El parcial 2 pedía comentar el orden de `minimo`, `contarHojas` y `nivel` en un ABB balanceado y en uno degenerado. Escribí los tres comentarios.

<details><summary>Respuesta</summary>

- `minimo`: baja solo por la izquierda → O(h). Balanceado **O(log n)**; degenerado **O(n)** (por ejemplo, si se insertó en orden decreciente).
- `contarHojas`: tiene que visitar **todos** los nodos → **O(n) en los dos casos**.
- `nivel(x)`: baja un camino como una búsqueda → O(h). Balanceado **O(log n)**; degenerado **O(n)**.
</details>

**A3.** ¿Cuántos elementos entran en un `ArrayQueue` de la cátedra recién creado? ¿Y en un `ArrayStack`?

<details><summary>Respuesta</summary>

`ArrayQueue`: **99** (el arreglo es de 100, pero dice "llena" cuando `size == length - 1`, y no se agranda). `ArrayStack`: ilimitado, porque duplica el arreglo cuando se llena (`resizeArray`).
</details>

---

## B. Conceptos

**B1.** ¿Qué diferencia hay entre un TDA y su implementación? Dá un ejemplo con clases de la cátedra.

<details><summary>Respuesta</summary>

El TDA es **qué** operaciones hay y qué hacen (la interfaz: `Stack<E>`, `Queue<E>`, `GrafoTDA<E>`). La implementación es **cómo** se hace (`LinkedStack` con nodos, `ArrayStack` con arreglo; `GrafoEst` con matriz, `GrafoDin` con listas). El usuario programa contra la interfaz y puede cambiar de implementación sin tocar su código.
</details>

**B2.** ¿Qué significa ser "usuario" y qué significa ser "implementador" de un TDA? ¿Qué podés usar en cada caso?

<details><summary>Respuesta</summary>

**Usuario:** solo usa los métodos públicos de la interfaz (`push`, `existeArista`...), desde otra clase. **Implementador:** escribe dentro de la clase y puede usar los atributos y los nodos (`head`, `raiz`, `mAdy`). En un enunciado, "implemente X usando Y" significa que sos implementador de X pero **usuario** de Y.
</details>

**B3.** ¿Por qué no hay que "exponer estructuras internas"? ¿Cómo se evita?

<details><summary>Respuesta</summary>

Si un método devuelve la referencia a la pila, lista o árbol interno, el usuario puede modificarla desde afuera y romper las invariantes del TDA (por ejemplo, desordenar un historial). Se evita devolviendo **copias** (una lista o un arreglo nuevos) y sin destruir la estructura original al armarlas (se pasa a una auxiliar y se restaura).
</details>

**B4.** ¿Por qué en Java no se puede hacer `new E[n]`? ¿Qué se hace en su lugar? ¿Y en un árbol con `E extends Comparable<E>`?

<details><summary>Respuesta</summary>

Por el *type erasure*: en tiempo de ejecución no se sabe qué es E. Se hace `(E[]) new Object[n]` con `@SuppressWarnings("unchecked")`. Si E tiene la cota `Comparable<E>`, el borrado de E es `Comparable`, y hay que hacer `(E[]) new Comparable[n]`: con `Object[]` salta una **ClassCastException**.
</details>

**B5.** ¿Qué diferencia hay entre `Comparable` y `Comparator`? ¿Cuál usan el ABB y el AVL de la cátedra?

<details><summary>Respuesta</summary>

`Comparable` es el orden "natural" del objeto (`a.compareTo(b)`, se implementa dentro de la clase). `Comparator` es un objeto aparte que compara dos (`comp.compare(a, b)`), y permite tener varios criterios. Los árboles de la cátedra reciben un `Comparator` en el constructor, y `DefaultComparator` lo arma usando el `compareTo` de los elementos.
</details>

**B6.** ¿Qué es el caso base y qué es el caso general de una recursión? Señalalos en `alturaAux` del ABB.

<details><summary>Respuesta</summary>

El **caso base** se resuelve sin llamarse de nuevo y es el que corta la recursión. El **caso general** se llama a sí mismo con un problema más chico que se acerca al caso base. En `alturaAux(n)`: el caso base es "n es dummy → −1" y el caso general es `1 + max(alturaAux(izq), alturaAux(der))`.
</details>

**B7.** ¿Qué ventaja tienen los nodos **dummy** del ABB de la cátedra?

<details><summary>Respuesta</summary>

Nunca hay `null` donde iría un hijo: la búsqueda siempre termina en un nodo (real o dummy). Para **insertar**, se busca y, si se llega a un dummy, se le pone el elemento y se le cuelgan dos dummies nuevos, sin casos especiales para la raíz ni para "¿era hijo izquierdo o derecho?".
</details>

**B8.** Estática vs dinámica: ventajas y desventajas.

<details><summary>Respuesta</summary>

**Estática (arreglo):** acceso por índice O(1) y buena localidad, pero tiene tamaño fijo (o un resize costoso de O(n)) y puede desperdiciar espacio. **Dinámica (nodos):** crece de a un nodo y no hay que agrandarla, pero cada nodo ocupa memoria extra por el puntero y no hay acceso directo por posición.
</details>

**B9.** Matriz de adyacencia vs listas de adyacencia: ¿cuándo conviene cada una?

<details><summary>Respuesta</summary>

**Matriz:** usa O(n²) de memoria. Responde "¿hay arista u→v?" en O(1) (más el mapeo a índice) y obtener predecesores cuesta O(n), recorriendo la columna. Conviene en grafos **densos**. **Listas:** usan O(n + a). Recorrer los adyacentes cuesta O(grado), pero los predecesores cuestan O(n + a). Convienen en grafos **ralos**.
</details>

**B10.** BFS y DFS: ¿qué estructura usa cada uno? ¿Por qué en BFS se marca como visitado al **encolar** y no al desencolar?

<details><summary>Respuesta</summary>

BFS usa una **cola** (recorre por niveles: sirve para distancia mínima en cantidad de aristas). DFS usa una **pila** o recursión. Si se marcara al desencolar, un mismo vértice podría entrar varias veces a la cola (desde distintos vecinos) antes de ser procesado.
</details>

**B11.** ¿Por qué el AVL garantiza O(log n) y el ABB no? Dá una secuencia que degenere un ABB.

<details><summary>Respuesta</summary>

El AVL mantiene en cada nodo |altura(der) − altura(izq)| ≤ 1 rotando después de insertar o eliminar, y eso acota la altura a O(log n). El ABB no se rebalancea: insertando **1, 2, 3, 4, 5** (en orden) queda una "lista" de altura n−1.
</details>

---

## C. Papel: ABB

**C1.** Insertá en un ABB vacío: `50, 30, 70, 20, 40, 60, 80, 35, 45, 65`.
a) Dibujalo. b) Pre-order, in-order y post-order. c) Altura (en aristas) y cantidad de hojas. d) Recorrido por niveles.

<details><summary>Respuesta</summary>

a) `50(30(20, 40(35, 45)), 70(60(-, 65), 80))`
```
            50
         /      \
      30          70
     /  \        /  \
   20    40    60    80
        /  \     \
      35    45    65
```
b) Pre: `50 30 20 40 35 45 70 60 65 80`. In: `20 30 35 40 45 50 60 65 70 80`. Post: `20 35 45 40 30 65 60 80 70 50`.
c) Altura **3**, hojas **5** (20, 35, 45, 65, 80).
d) `50 30 70 20 40 60 80 35 45 65`.
</details>

**C2.** Sobre el árbol de C1, eliminá en orden `20`, `30` y `50`. Dibujá después de cada uno y decí qué caso es.

<details><summary>Respuesta</summary>

- `-20` (es **hoja**): `50(30(-, 40(35, 45)), 70(60(-, 65), 80))`
- `-30` (tiene **un solo hijo**, el 40, que sube a su lugar): `50(40(35, 45), 70(60(-, 65), 80))`
- `-50` (tiene **dos hijos**: lo reemplaza el mínimo del subárbol derecho, el **60**, y el 65 sube al lugar del 60): `60(40(35, 45), 70(65, 80))`
</details>

**C3.** El pre-order de un ABB es `40 25 10 5 30 28 60 50 70`. Reconstruilo y escribí su post-order.

<details><summary>Respuesta</summary>

`40(25(10(5, -), 30(28, -)), 60(50, 70))`. Post-order: `5 10 28 30 25 50 70 60 40`.
(El primero del pre-order es la raíz; los menores que ella van al subárbol izquierdo, en el mismo orden.)
</details>

**C4.** En el árbol de C1, ¿qué devuelven `sucesor(45)`, `sucesor(50)` y `contarEnRango(33, 62)`?

<details><summary>Respuesta</summary>

`sucesor(45) = 50`, `sucesor(50) = 60`, `contarEnRango(33, 62) = 5` (35, 40, 45, 50, 60).
</details>

---

## D. Papel: AVL

**D1.** Insertá en un AVL vacío: `30, 20, 10, 25, 28, 40, 50, 45`. En cada inserción que lo desbalancee indicá **en qué nodo**, **qué caso** es (IZQ-IZQ, IZQ-DER, DER-DER, DER-IZQ) y qué rotación se hace. Dibujá el árbol final.

<details><summary>Respuesta</summary>

| Inserto | Desbalance | Caso | Rotación | Árbol |
|---|---|---|---|---|
| 30, 20 | no | | | `30(20, -)` |
| 10 | en **30** (bf −2) | IZQ-IZQ | simple a derecha | `20(10, 30)` |
| 25 | no | | | `20(10, 30(25, -))` |
| 28 | en **30** (bf −2) | IZQ-DER | doble (izq sobre 25, der sobre 30) | `20(10, 28(25, 30))` |
| 40 | en **20** (bf +2) | DER-DER | simple a izquierda | `28(20(10, 25), 30(-, 40))` |
| 50 | en **30** (bf +2) | DER-DER | simple a izquierda | `28(20(10, 25), 40(30, 50))` |
| 45 | no | | | `28(20(10, 25), 40(30, 50(45, -)))` |

Final:
```
            28
          /    \
        20      40
       /  \    /  \
     10   25  30   50
                  /
                45
```
</details>

**D2.** Insertá `10, 20, 30, 40, 50, 25` en un AVL. Después eliminá `10`, `25` y `20` (en ese orden). ¿Hace falta rotar en alguna?

<details><summary>Respuesta</summary>

Después de insertar: `30(20(10, 25), 40(-, 50))`. (Con el 25 hay desbalance en la raíz 20, caso DER-IZQ, y una rotación doble deja al 30 como raíz).
- `-10`: `30(20(-, 25), 40(-, 50))`, sin rotar.
- `-25`: `30(20, 40(-, 50))`, sin rotar (la raíz queda con bf +1).
- `-20`: `30(-, 40(-, 50))` tiene bf +2 en 30 y el hijo derecho tiene bf +1 → rotación **simple** a izquierda → `40(30, 50)`.
</details>

**D3.** Insertá `1, 2, 3, 4, 5, 6, 7` en un AVL. ¿Cómo queda? Comparalo con un ABB con los mismos datos.

<details><summary>Respuesta</summary>

AVL: `4(2(1, 3), 6(5, 7))`, perfectamente balanceado, con altura 2 (hubo cuatro rotaciones simples DER-DER, al insertar 3, 5, 6 y 7). El ABB queda degenerado: `1(-, 2(-, 3(...)))`, con altura 6.
</details>

---

## E. Papel: ¿qué imprime?

**E1.**
```java
Stack<Integer> p = new LinkedStack<Integer>();
Queue<Integer> c = new LinkedQueue<Integer>();
for (int i = 1; i <= 4; i++) { p.push(i); c.enqueue(i * 10); }
p.pop();
c.enqueue(p.pop());
System.out.println(c.dequeue() + " " + p.top() + " " + c.size());
```
<details><summary>Respuesta</summary>

`10 2 4`. La pila queda 1,2 (tope 2); la cola es 10,20,30,40,3 → sale el 10 y quedan 4.
</details>

**E2.**
```java
LinkedPriorityQueue<Integer, String> pq = new LinkedPriorityQueue<Integer, String>();
pq.insert(3, "a"); pq.insert(1, "b"); pq.insert(3, "c"); pq.insert(2, "d"); pq.insert(1, "e");
while (!pq.isEmpty()) System.out.print(pq.removeMin().getValue());
```
<details><summary>Respuesta</summary>

`bedac`. Menor clave primero y, a igual clave, en orden de llegada.
</details>

**E3.** ¿Qué pasa con este código? ¿Cómo lo arreglás?
```java
GrafoDin<String> g = new GrafoDin<String>();
g.agregarVertice("A"); g.agregarVertice("B");
String[] vs = g.vertices();
```
<details><summary>Respuesta</summary>

`ClassCastException`: `vertices()` crea un `Object[]` y lo castea a `E[]`. Hay que recibirlo como `Object[] vs = g.vertices();` o trabajar dentro de un método genérico `<E>` con `E[] vs`.
</details>

**E4.** Encontrá el error del `remove(E)` de la `LinkedList` de la cátedra y explicá cómo lo corregirías.

<details><summary>Respuesta</summary>

1) Si x está en la cabeza, hace `removeFirst()` pero **no termina**: sigue buscando en el resto y termina en NullPointerException. 2) El `while` evalúa `aux.getNext().getElement()` sin verificar que `aux.getNext()` no sea null, así que si x no está también da NPE en vez de la `MyException`. Corrección: usar `if / else` (si es el primero, `removeFirst`; si no, buscar el anterior con `while (ant.getNext() != null && !ant.getNext().getElement().equals(x))` y lanzar la excepción si `ant.getNext() == null`). Está resuelto en `eliminar(x)` de la etapa 1.
</details>
