package etapa2;

import List.MyException;
import Stack.Stack;
import queue.LinkedQueue;
import queue.Queue;

/*
 * ETAPA 2 - Ejercicio 6: el TDA Pila implementado SOLO con dos colas de la cátedra
 * (al revés del ejercicio 2 del parcial 1). Nada de LinkedStack ni java.util.
 *
 * Pista: en cada push, encolás el nuevo en la cola VACÍA y le pasás detrás todo lo de la otra.
 *        Así el último que entró queda siempre al frente. Después intercambiás los nombres.
 *        push O(n), pop/top O(1). (También se puede al revés: push O(1) y pop O(n).)
 *
 * Ejemplo: push 1,2,3 -> pop 3 ; top 2 ; push 4 -> pop 4 ; pop 2 ; pop 1 ; pop -> error
 */
public class PilaConColas<E> implements Stack<E> {
	private Queue<E> principal; // al frente está el tope
	private Queue<E> auxiliar;  // siempre vacía entre operaciones

	public PilaConColas() {
		principal = new LinkedQueue<E>();
		auxiliar = new LinkedQueue<E>();
	}

	public void push(E x) {
		auxiliar.enqueue(x);
		while (!principal.isEmpty())
			auxiliar.enqueue(principal.dequeue());
		Queue<E> tmp = principal;
		principal = auxiliar;
		auxiliar = tmp;
	}

	public E pop() {
		if (principal.isEmpty())
			throw new MyException("Pila vacía");
		return principal.dequeue();
	}

	public E top() {
		if (principal.isEmpty())
			throw new MyException("Pila vacía");
		return principal.front();
	}

	public boolean isEmpty() {
		return principal.isEmpty();
	}

	public int size() {
		return principal.size();
	}
}
