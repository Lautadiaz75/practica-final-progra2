package etapa1;

import Stack.LinkedStack;
import Stack.Stack;
import queue.LinkedQueue;
import queue.Queue;

/*
 * ETAPA 1 - Ejercicio 1 (guiado): pilas y colas como USUARIO.
 *
 * Como USUARIO solo podés usar las operaciones de la interfaz:
 *   Stack: push, pop, top, isEmpty, size
 *   Queue: enqueue, dequeue, front, isEmpty, size
 * No podés tocar nodos ni head/tail.
 *
 * El truco que se repite en TODOS: para "mirar" una pila/cola hay que sacar los elementos,
 * así que los pasás a una auxiliar y después los devolvés (restaurar).
 *   - Cola -> cola aux -> cola: queda en el MISMO orden.
 *   - Pila -> pila aux: queda INVERTIDA. Al volver a pasarla, vuelve al orden original.
 *
 * Corré etapa1.CorregirEtapa1 para ver cómo vas.
 */
public class UsuarioPilasColas {

	/*
	 * 1a) contar(c): cuántos elementos tiene c, SIN usar size() y dejándola igual que estaba.
	 * PASOS:
	 *   1) Queue<E> aux = new LinkedQueue<E>();  int n = 0;
	 *   2) while (!c.isEmpty()) { aux.enqueue(c.dequeue()); n++; }
	 *   3) while (!aux.isEmpty()) c.enqueue(aux.dequeue());     // restaurar
	 *   4) return n;
	 */
	public static <E> int contar(Queue<E> c) {

		Queue<E> aux = new LinkedQueue<E>(); 
		int n = 0;
		while (!c.isEmpty()) { 
			aux.enqueue(c.dequeue());
			n++;
		}
		while (!aux.isEmpty()) {
			c.enqueue(aux.dequeue());
		}
		return n;
	}

	/*
	 * 1b) invertir(c): da vuelta la cola c (la modifica). Usá una pila.
	 *     cola 1,2,3 (1 al frente) -> queda 3,2,1
	 * PASOS:
	 *   1) pasar todo de la cola a una pila (el último que entra a la pila es el 3)
	 *   2) pasar todo de la pila a la cola (sale primero el 3)
	 */
	public static <E> void invertir(Queue<E> c) {
		
		Stack<E> aux = new LinkedStack<E>();
		while (!c.isEmpty()) {
			aux.push(c.dequeue());
		}
		while (!aux.isEmpty()) {
			c.enqueue(aux.pop());
		}
	}

	/*
	 * 1c) fondo(p): el elemento del FONDO de la pila, dejándola como estaba.
	 *     Si la pila está vacía: throw new List.MyException("...").
	 *     pila con push 1,2,3 -> fondo = 1
	 * PASOS:
	 *   1) si está vacía -> throw
	 *   2) pasar todo a una pila aux; el ÚLTIMO que pasaste es el fondo -> guardalo
	 *   3) devolver todo de aux a p (vuelve al orden original)
	 *   4) return fondo
	 */
	public static <E> E fondo(Stack<E> p) {
		if (p.isEmpty()) {
			throw new List.MyException("Lista vacia");
		}
		Stack<E> aux = new LinkedStack<E>();
		while (!p.isEmpty()) {
			aux.push(p.pop());
		}
		E devolver = aux.top();
		while (!aux.isEmpty()) {
			p.push(aux.pop());
		}
		return devolver;
	}

	/*
	 * 1d) eliminarTodos(c, x): saca de c TODAS las apariciones de x, manteniendo el orden del resto.
	 *     cola 1,2,1,3,1 y x=1 -> queda 2,3
	 * PASOS:
	 *   1) recorrer c pasando a una cola aux SOLO los que no son x  (comparar con equals, NO ==)
	 *   2) devolver todo de aux a c
	 */
	public static <E> void eliminarTodos(Queue<E> c, E x) {
		Queue<E> aux = new LinkedQueue<E>();
		while (!c.isEmpty()) {
			E e = c.dequeue();
			if(!e.equals(x)){
				aux.enqueue(e);
			}
		}
		while (!aux.isEmpty()) {
			c.enqueue(aux.dequeue());
		}
	}

	/*
	 * 1e) copiar(p): devuelve una pila NUEVA igual a p (mismo tope), y p queda como estaba.
	 * PASOS:
	 *   1) pasar p a una aux (queda invertida)
	 *   2) al devolver cada elemento de aux, pushearlo en p Y en la copia
	 *      (las dos quedan en el orden original)
	 */
	public static <E> Stack<E> copiar(Stack<E> p) {

		Stack<E> aux = new LinkedStack<E>();
		Stack<E> copia = new LinkedStack<E>();

		while (!p.isEmpty()) {
			aux.push(p.pop());
		}
		while (!aux.isEmpty()) {
			E e = aux.pop();
			p.push(e);
			copia.push(e);
		}
		return copia;

		
	}
}
 