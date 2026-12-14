# Práctica para el final de Programación 2

> **Para el final:** abrí [GUIA_FINAL.md](GUIA_FINAL.md), un índice de qué ejercicio resuelto usar para cada tipo de consigna, la API de la cátedra y los moldes.

Todo está armado sobre **el código de ayuda 2026 del profe**, que es el que vas a tener en el final, con correctores automáticos. Se avanza de más guiado a menos guiado.

---

## 1. Lo que encontré en la carpeta

| Archivo | Qué es | ¿Sirve? |
|---|---|---|
| `Parcial 1` y `Parcial 2` (PDF) | Los parciales 2026 | **Sí.** Muestran el formato del final (ver abajo). |
| `Parcial1/2_..._codigo_ayuda` | Código de la cátedra 2026 | **Sí, es la base de todo.** Está acá adentro, en `Practica/src`. |
| `progra2-tpos-main` | Tus TPO1 y TPO2, la guía del oral y una práctica del 2.º parcial | Sí, pero **la práctica del 2.º parcial usa el código 2025**, con otro AVL (sin dummies y con `insert/delete/exists`). |
| `trabajo-practico-progra2-main` | **Copia idéntica** de TPO1 | Repetido. |
| `estructura-de-datos-java-master` | **Idéntico** a `progra2-tpos-main/tdas-propios` | Repetido. Son tus TDAs, no los de la cátedra. |
| `progra2-practica-master` | Ejercicios de Java básico (clases 1, 3 y 4) | Solo para repasar sintaxis. |

### Cómo toma el profe (los dos parciales siguen el mismo molde)

3 ejercicios en 90 minutos (más 30 de teoría en MS Forms):

1. **Agregar métodos a una estructura de la cátedra** como implementador (P1: pila con prioridad; P2: `minimo`, `contarHojas` y `nivel` recursivos en el ABB, **comentando el orden**).
2. **Resolver algo usando otro TDA** como usuario (P1: cola con dos pilas; P2: sugerencias de amistad con `GrafoTDA`).
3. **Diseñar un TDA nuevo** combinando estructuras (P1: playlist con cola + pila; P2: agenda de turnos sobre el AVL).

Siempre pide: **genéricos, excepciones, nada de `java.util`, no exponer estructuras internas y un programa de prueba**. En el P2 también: "evite duplicar lógica" y "no recorrer el árbol completo".

---

## 2. Qué hay acá

```
Practica_Final/
├── LEEME.md                    ← esto
├── TRAMPAS_CODIGO_CATEDRA.md   ← bugs y rarezas del código del profe (probados). LEER ANTES DE EMPEZAR
├── TEORIA_Y_PAPEL.md           ← órdenes, conceptos, ABB/AVL a mano, "¿qué imprime?" (con respuestas)
├── SIMULACRO_1.md              ← final simulado 1 (sin ayuda)
├── SIMULACRO_2.md              ← final simulado 2 (sin ayuda)
├── Practica/                   ← ACÁ TRABAJÁS (proyecto Eclipse "PracticaFinal")
│   └── src/
│       ├── List, Stack, queue, priorityQueue, abb, avl, grafo   ← código de la cátedra 2026
│       ├── etapa1/   ← ejercicios GUIADOS + CorregirEtapa1
│       ├── etapa2/   ← ejercicios con PISTAS + CorregirEtapa2
│       └── simulacro1/, simulacro2/   ← vacíos: ahí van tus clases de los simulacros
├── correctores_simulacros/     ← correctores de los simulacros (se copian al terminar)
├── Soluciones/                 ← todo resuelto (proyecto "PracticaFinal_Soluciones"); pasa el 100% de las pruebas
└── correr.ps1                  ← compilar y correr desde la terminal
```

Algunos ejercicios se escriben **dentro** de las clases de la cátedra, como en el parcial. Están al final de `List/LinkedList.java`, `abb/arbolBB.java` y `avl/AVL.java`, en la sección `MIS EJERCICIOS`.

---

## 3. Cómo abrirlo y correrlo

**VS Code** (con el *Extension Pack for Java*): *File → Open Folder* → elegís `Practica_Final`. Esperá a que termine de cargar Java (abajo a la derecha dice "Java: Ready"). Reconoce solo los dos proyectos (`PracticaFinal` y `PracticaFinal_Soluciones`). Para corregir: abrí `Practica/src/etapa1/CorregirEtapa1.java` y hacé click en **Run** arriba del `main`. La salida aparece en la terminal de abajo.
- Si querés no ver las soluciones mientras practicás, abrí directamente la carpeta `Practica_Final/Practica` (los `.md` los leés aparte).
- Si algo aparece en rojo y no debería, probá *Ctrl+Shift+P → "Java: Clean Java Language Server Workspace"*.

**Eclipse:** *File → Import → General → Existing Projects into Workspace*, elegís la carpeta `Practica_Final` e importás `PracticaFinal` (y `PracticaFinal_Soluciones` si la querés a mano). Para corregir: click derecho en `etapa1/CorregirEtapa1.java` → *Run As → Java Application*.

**Terminal** (parado en `Practica_Final`):
```powershell
powershell -ExecutionPolicy Bypass -File .\correr.ps1 etapa1.CorregirEtapa1
```

El corrector muestra, por cada caso:
```
  [OK]    nivel(50) = 3
  [MAL]   altura() -> esperaba 4 pero dio 5
  [FALTA] contarHojas()
```
Al final aparece el resumen `OK: 12   MAL: 1   FALTAN: 35`. Al principio todo da `[FALTA]`, y es normal.

**Cómo resolver un ejercicio:** buscá el método, borrá la línea `throw new RuntimeException("PENDIENTE")` y escribí tu código. Corré el corrector cada vez que termines uno.

---

## 4. Plan

### Etapa 1: guiada (`Practica/src/etapa1` + `MIS EJERCICIOS`)
Cada método trae los **pasos** escritos en un comentario. La idea es que fijes los patrones que se repiten en todos los finales.

| Ej | Dónde | Qué practicás |
|---|---|---|
| 1 | `etapa1/UsuarioPilasColas.java` | Usuario de pila/cola: recorrer sin destruir, invertir, copiar. |
| 2 | Final de `List/LinkedList.java` | Implementador de lista: `contiene`, `eliminar` (el `remove` corregido), `invertir`. |
| 3 | Final de `abb/arbolBB.java` | **Recursión en el ABB**: `minimo`, `contarHojas`, `nivel` (= el Ej. 1 del parcial 2), `altura` y `inordenLista`. |
| 4 | `etapa1/UsuarioGrafo.java` | Usuario de grafo: `adyacentes`, `gradoEntrada`, `amigosEnComun` y `sugerencias` (= el Ej. 2 del parcial 2). |

### Etapa 2: con pistas cortas (`Practica/src/etapa2`)
Solo una pista por método. En las clases nuevas **los atributos los elegís vos**.

| Ej | Qué es | Se parece a... |
|---|---|---|
| 5 | `PilaConMaximo`: `max()` en O(1) con dos pilas | MinStack (P1) |
| 6 | `PilaConColas`: Stack con dos colas | Cola con dos pilas (P1) |
| 7 | `Navegador`: atrás/adelante | Playlist (P1) |
| 8 | ABB: `maximo`, `contarEnRango` con poda, `sucesor`, `porNiveles` | Ej. 1 del P2 y "no recorrer el árbol completo" |
| 9 | `RecorridosGrafo`: BFS, `hayCamino` y `distancia` | Grafos (P2) |
| 10 | `Inventario` sobre el AVL (+ `obtener`, `maximo`, `piso` y `rango` en el AVL) | Agenda de turnos (P2) |

### Teoría (`TEORIA_Y_PAPEL.md`)
Hacela **entre la etapa 2 y los simulacros**. Te sirve para la parte de MS Forms y para los comentarios de orden que pide el código.

### Etapa 3: simulacros (solo)
`SIMULACRO_1.md` y después `SIMULACRO_2.md`. **90 minutos con cronómetro**, sin mirar nada. Tus clases van en `Practica/src/simulacroN/`. Cuando termines, copiá el corrector de `correctores_simulacros/` a esa carpeta y corrélo. Si **no compila**, es porque algún nombre o firma no coincide con el enunciado (el error te dice cuál). Recién después mirá `Soluciones/`.

> Si te trabás más de 15 minutos en algo: mirá la solución de **ese** método, cerrala y escribilo de nuevo sin mirar. Al día siguiente volvé a hacerlo de cero.

---

## 5. Checklist antes de entregar (en el final)

- [ ] ¿Respeté exactamente los nombres y firmas del enunciado?
- [ ] ¿Genéricos (`<E>`, `<E extends Comparable<E>>`)?
- [ ] ¿Cada "Error si..." tira una excepción (`MyException`)? ¿Validé que los vértices existan **antes** de llamar al grafo?
- [ ] ¿Nada de `java.util`? (`Scanner` en el `main` sí se puede.)
- [ ] ¿Nada de `break`, `continue` ni `return` adentro de un `while`? Uso banderas: `while (... && !encontrado)`.
- [ ] ¿Devuelvo **copias** (listas nuevas) y no destruyo la estructura al recorrerla?
- [ ] ¿Comparo con `equals` / `compareTo`, nunca con `==`?
- [ ] ¿Comenté el orden de cada método si lo piden (balanceado vs degenerado)?
- [ ] ¿Hice el programa de prueba con los ejemplos del enunciado **y** con casos de error (`try/catch`)?
- [ ] ¿Reusé métodos en vez de duplicar lógica?
