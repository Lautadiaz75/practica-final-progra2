# Guía rápida para el final

Índice de todo lo resuelto en `Practica/src`. Todo compila y pasa los correctores: etapa 1 (48), etapa 2 (76), simulacro 1 (40) y simulacro 2 (48).

Antes de escribir código, leé [TRAMPAS_CODIGO_CATEDRA.md](TRAMPAS_CODIGO_CATEDRA.md) (bugs del código del profe). Para la parte de teoría está [TEORIA_Y_PAPEL.md](TEORIA_Y_PAPEL.md).

Los números de línea son los del día en que se armó esta guía. Si editás un archivo, pueden correrse un poco.

---

## 1. "Me piden X": ¿dónde lo tengo resuelto?

### Ejercicio tipo 1: agregar métodos a una estructura de la cátedra (implementador)

| Me piden... | Archivo | Técnica |
|---|---|---|
| Recorrer / buscar / borrar en la lista | [List/LinkedList.java:167](Practica/src/List/LinkedList.java#L167) `contiene`, `:191` `eliminar` | puntero `anterior` + `getNext()` |
| Invertir la lista | [List/LinkedList.java:218](Practica/src/List/LinkedList.java#L218) | 3 punteros (`ant`, `act`, `sig`) |
| Sacar repetidos sin estructuras auxiliares | [List/LinkedList.java:230](Practica/src/List/LinkedList.java#L230) | doble `while`, mantener `size` |
| Sublista por posiciones | [List/LinkedList.java:246](Practica/src/List/LinkedList.java#L246) | validar rango → `MyException` |
| Capicúa | [List/LinkedList.java:261](Practica/src/List/LinkedList.java#L261) | apilar todo y comparar |
| ABB: mínimo / máximo | [abb/arbolBB.java:212](Practica/src/abb/arbolBB.java#L212) / [:301](Practica/src/abb/arbolBB.java#L301) | ir siempre a izq / der |
| ABB: contar hojas, nivel, altura | [abb/arbolBB.java:229](Practica/src/abb/arbolBB.java#L229), `:248`, `:266` | recursión con nodo dummy |
| ABB: inorden a lista | [abb/arbolBB.java:285](Practica/src/abb/arbolBB.java#L285) | izq → agregar → der |
| ABB: contar en rango (con poda) | [abb/arbolBB.java:315](Practica/src/abb/arbolBB.java#L315) | no bajar donde no puede haber nada |
| ABB: sucesor (menor > x) | [abb/arbolBB.java:337](Practica/src/abb/arbolBB.java#L337) | iterativo con `candidato`, O(h) |
| ABB: por niveles | [abb/arbolBB.java:356](Practica/src/abb/arbolBB.java#L356) | cola de **nodos** |
| ABB: contar en nivel k | [abb/arbolBB.java:380](Practica/src/abb/arbolBB.java#L380) | recursión con `k - 1` |
| ABB: camino raíz → x | [abb/arbolBB.java:394](Practica/src/abb/arbolBB.java#L394) | bajar como búsqueda y agregar |
| ABB: k-ésimo menor | [abb/arbolBB.java:413](Practica/src/abb/arbolBB.java#L413) | inorden con contador `int[]` |
| AVL: obtener (elemento guardado) | [avl/AVL.java:307](Practica/src/avl/AVL.java#L307) | `buscar(x).getElemento()` |
| AVL: máximo | [avl/AVL.java:312](Practica/src/avl/AVL.java#L312) | ojo con el árbol vacío |
| AVL: piso (mayor ≤ x) | [avl/AVL.java:327](Practica/src/avl/AVL.java#L327) | espejo del sucesor |
| AVL: rango [a, b] a lista | [avl/AVL.java:345](Practica/src/avl/AVL.java#L345) | inorden con poda |
| AVL: inorden a lista | [avl/AVL.java:361](Practica/src/avl/AVL.java#L361) | igual que ABB |

### Ejercicio tipo 2: resolver algo usando otro TDA (usuario)

| Me piden... | Archivo |
|---|---|
| Contar / invertir / copiar / eliminar en pila o cola **sin romperla** | [etapa1/UsuarioPilasColas.java](Practica/src/etapa1/UsuarioPilasColas.java): `contar :33`, `invertir :54`, `fondo :75`, `eliminarTodos :97`, `copiar :117` |
| Pila implementada con colas | [etapa2/PilaConColas.java](Practica/src/etapa2/PilaConColas.java) |
| Grafo: existe vértice, adyacentes, grado de entrada | [etapa1/UsuarioGrafo.java](Practica/src/etapa1/UsuarioGrafo.java): `:39`, `:57`, `:77` |
| Grafo: amigos en común, sugerencias de amistad | [etapa1/UsuarioGrafo.java:99](Practica/src/etapa1/UsuarioGrafo.java#L99), [:126](Practica/src/etapa1/UsuarioGrafo.java#L126) |
| Grafo dirigido: seguidos, seguidores, mutuos, recomendados | [simulacro1/RedSeguidores.java](Practica/src/simulacro1/RedSeguidores.java): `:32`, `:42`, `:52`, `:65` |
| BFS: alcanzables, hay camino, distancia mínima | [etapa2/RecorridosGrafo.java](Practica/src/etapa2/RecorridosGrafo.java): `:28`, `:58`, `:65` |
| BFS con límite de k pasos | [simulacro2/MapaSubte.java:84](Practica/src/simulacro2/MapaSubte.java#L84) |

### Ejercicio tipo 3: diseñar un TDA nuevo combinando estructuras

| TDA | Usa por dentro | Archivo |
|---|---|---|
| Pila con máximo en O(1) | 2 pilas (datos + máximos) | [etapa2/PilaConMaximo.java](Practica/src/etapa2/PilaConMaximo.java) |
| Navegador atrás/adelante | 2 pilas + actual | [etapa2/Navegador.java](Practica/src/etapa2/Navegador.java) |
| Guardia por urgencia (y FIFO a igual urgencia) | cola con prioridad + pila de atendidos | [simulacro1/GuardiaHospital.java](Practica/src/simulacro1/GuardiaHospital.java) |
| Inventario ordenado por código (piso, rango) | AVL | [etapa2/Inventario.java](Practica/src/etapa2/Inventario.java) |
| Conjunto (unión, intersección) | AVL | [simulacro2/ConjuntoAVL.java](Practica/src/simulacro2/ConjuntoAVL.java) |
| Mapa de subte (grafo no dirigido con pesos) | grafo (aristas en los dos sentidos) | [simulacro2/MapaSubte.java](Practica/src/simulacro2/MapaSubte.java) |

¿Qué estructura elijo?

| Si el enunciado dice... | Usá |
|---|---|
| "el último que..." / deshacer / historial / del más reciente al más antiguo | pila (`LinkedStack`) |
| "en orden de llegada" / FIFO | cola (`LinkedQueue`, que tiene `tail`: `enqueue` O(1)) |
| "el más urgente / prioritario" | `LinkedPriorityQueue` (menor clave sale primero; a igual clave, FIFO) |
| "ordenado", "sin recorrer todo", "el anterior/siguiente a", "entre a y b", O(log n) | AVL |
| relaciones entre elementos, "conectado", "sigue a", caminos | grafo (`GrafoDin`) |

---

## 2. API de la cátedra (nombres exactos)

| Estructura | Métodos |
|---|---|
| `List.LinkedList<E>` | `addFirst`, `addLast` (**O(n), no tiene tail**), `removeFirst`, `removeLast`, `remove(x)`, `getSize()`, `elementAt(i)`. Iterar: `First()`, `atEnd()`, `getCurrent()`, `advance()` |
| `Stack.LinkedStack<E>` | `push`, `pop` (**tira excepción si está vacía**), `top`, `isEmpty`, `size` |
| `queue.LinkedQueue<E>` | `enqueue`, `dequeue`, `front`, `isEmpty`, `size` |
| `priorityQueue.LinkedPriorityQueue<K,V>` | `insert(clave, valor)`, `min()`, `removeMin()` → `Entry` con `getKey()` y `getValue()`, `isEmpty`, `size`. **No se puede recorrer.** |
| `abb.arbolBB<E>` | `new arbolBB<E>(new DefaultComparator<E>())`, `insertar`, `eliminar`, `pertenece` |
| `avl.AVL<E>` | `new AVL<E>(new abb.DefaultComparator<E>())`, `insertar` (**si ya existe reemplaza en silencio**), `eliminar` (devuelve el elemento o null), `pertenece`, `size()` |
| `grafo.GrafoTDA<E>` | `agregarVertice`, `eliminarVertice`, `vertices()`, `agregarArista(v1, v2, peso)`, `eliminarArista`, `existeArista`, `pesoArista`. Usá `new GrafoDin<E>()` (`GrafoEst` necesita `inicializarGrafo()`) |

**Excepciones:** hay dos `MyException`: `List.MyException` (lista y pila) y `queue.MyException` (cola y cola con prioridad). Si necesitás las dos, escribí una con el paquete adelante.

---

## 3. Moldes para copiar

**Recursión en ABB/AVL** (los nodos vacíos son dummies, no `null`):
```java
public int algo() { return algoAux(raiz); }
private int algoAux(NodoABB<E> n) {
    if (n.getElemento() == null) return 0;            // caso base: dummy
    return 1 + algoAux(n.getIzq()) + algoAux(n.getDer());
}
```

**Recorrer los vértices de un grafo** (sirve para `GrafoDin` y `GrafoEst`):
```java
E[] vs = g.vertices();
int i = 0;
while (i < vs.length && vs[i] != null) {
    E w = vs[i];
    if (g.existeArista(v, w)) { ... }
    i++;
}
```

**BFS:** ver `alcanzables` y `distancia` en [etapa2/RecorridosGrafo.java](Practica/src/etapa2/RecorridosGrafo.java). Una cola de pendientes, una lista de visitados, y cada vértice se marca **al encolarlo**. Para distancias, una segunda cola de `Integer` que avanza a la par.

**Recorrer una cola o pila sin romperla:** sacar todo a una auxiliar y volver a ponerlo (ver [etapa1/UsuarioPilasColas.java](Practica/src/etapa1/UsuarioPilasColas.java)).

---

## 4. Checklist antes de entregar

- [ ] Genéricos (`<E>`) en clases y métodos estáticos.
- [ ] Errores con `MyException`, con un mensaje que diga qué pasó.
- [ ] Nada de `java.util`, `break` ni `continue`.
- [ ] No exponer estructuras internas: devolver una **lista nueva**, nunca el atributo.
- [ ] Comentario con el **orden** de cada método (ojo: `addLast` de la cátedra es O(n)).
- [ ] Si piden recursivo: recursivo. Si piden "no recorrer todo el árbol": poda u O(h).
- [ ] Programa de prueba (`main`) por ejercicio, con algún caso de error en un `try/catch`.

---

## 5. Correr

```powershell
powershell -ExecutionPolicy Bypass -File .\correr.ps1 simulacro2.CorregirSimulacro2
```
O desde VS Code o Eclipse: **Run** sobre el `main` del corrector.
