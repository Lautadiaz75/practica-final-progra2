# Simulacro de final 1

**Tiempo: 90 minutos.** Cronometralo. Sin mirar `Soluciones/` ni tus TPOs, sin internet.
Podés usar todo el código de la cátedra que está en `Practica/src` (es el código de ayuda 2026).

Reglas, las de siempre: genéricos, errores con excepción (`MyException`), **nada de `java.util`**, nada de `break` ni `continue`, no exponer estructuras internas, y un **programa de prueba** por ejercicio.

> Respetá **exactamente** los nombres de clases y métodos: el corrector los usa.
> Tus clases nuevas van en `Practica/src/simulacro1/`.

---

## Ejercicio 1: Operaciones sobre la lista enlazada

En la `LinkedList` de la cátedra (`List/LinkedList.java`), como **implementador**, agregá:

- `void eliminarRepetidos()`: deja solo la **primera** aparición de cada elemento, sin usar estructuras auxiliares. `[1,2,1,3,2,2,4]` → `[1,2,3,4]`. No te olvides de mantener `size`.
- `LinkedList<E> sublista(int desde, int hasta)`: devuelve una lista **nueva** con los elementos de las posiciones `desde..hasta` (inclusive, la primera es la 0). La original no cambia. Error si `desde < 0`, `hasta >= tamaño` o `desde > hasta`. `[10,20,30,40,50].sublista(1,3)` → `[20,30,40]`.
- `boolean esCapicua()`: true si se lee igual de izquierda a derecha que al revés. Podés usar **una** pila de la cátedra. La lista vacía es capicúa.

Agregá como comentario el **orden** de cada método. Ojo con `sublista`: ¿cuánto cuesta el `addLast` de la cátedra?

## Ejercicio 2: Red de seguidores

Una red social **dirigida** se modela con `GrafoTDA<E>`: la arista `v → w` significa "v sigue a w" (los pesos no se usan). Creá la clase `RedSeguidores` con estos métodos **estáticos**, todos con la firma `public static <E> LinkedList<E> metodo(GrafoTDA<E> g, E v)`:

- `seguidos(g, v)`: a quiénes sigue v.
- `seguidores(g, v)`: quiénes siguen a v.
- `mutuos(g, v)`: los que v sigue **y** que también siguen a v.
- `recomendados(g, v)`: los w que son seguidos por alguien a quien v sigue, con w ≠ v y que v **todavía no sigue**. Sin repetidos.

Red de ejemplo (`Gabi` no sigue a nadie y nadie la sigue):
```
Ana→Beto  Ana→Caro  Beto→Ana  Beto→Dani  Caro→Dani  Caro→Eva  Dani→Ana  Eva→Fede  Fede→Caro

seguidores(Ana)    = [Beto, Dani]      mutuos(Ana)       = [Beto]
seguidores(Caro)   = [Ana, Fede]       mutuos(Caro)      = [ ]
recomendados(Ana)  = [Dani, Eva]       recomendados(Eva) = [Caro]
recomendados(Dani) = [Beto, Caro]      recomendados(Gabi)= [ ]
```
Requisitos: **solo** operaciones del TDA Grafo (sin tocar nodos ni matriz), error si v no existe, el orden dentro de las listas no importa, y **evitá duplicar lógica** entre los métodos. Programa de prueba con la red del ejemplo, incluyendo un caso de error.

## Ejercicio 3: TDA Guardia de hospital

Desarrollá el TDA `GuardiaHospital<P>` (P = paciente):

- `void llegar(P paciente, int urgencia)`: urgencia de 1 (la más urgente) a 5. Error si está fuera de rango.
- `P atender()`: saca al siguiente paciente: el de **menor** número de urgencia y, **a igual urgencia, el que llegó primero**. Lo devuelve. Error si no hay nadie esperando.
- `P ultimoAtendido()`: el último que se atendió (null si todavía no se atendió a nadie).
- `LinkedList<P> atendidos()`: los ya atendidos, del **más reciente al más antiguo**.
- `int cantidadEsperando()`.
- `int esperandoConUrgencia(int u)`: cuántos esperan con urgencia u.

Ejemplo: llegan Ana(3), Beto(1), Caro(3), Dani(2), Eva(1). Se atiende en este orden: Beto, Eva, Dani, Ana, Caro.

Requisitos: usá **estructuras de la cátedra** (pensá cuál conviene para cada cosa), genéricos, excepciones, no exponer estructuras internas y programa de prueba.

---

### Al terminar

1. Copiá `correctores_simulacros/CorregirSimulacro1.java` a `Practica/src/simulacro1/` y corrélo.
   Si **no compila**, el error te dice qué nombre o firma no coincide con el enunciado.
2. Recién después mirá `Soluciones/src/simulacro1/` y el final de `Soluciones/src/List/LinkedList.java`.
3. Puntuá: cada ejercicio vale un tercio. Mirá también lo que no corrige la máquina: comentarios de orden, programa de prueba, que no haya `break`, etc.
