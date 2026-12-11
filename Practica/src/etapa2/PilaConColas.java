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
	// TODO: completar

	public PilaConColas() {
		// TODO: completar
	}

	public void push(E x) {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public E pop() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public E top() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public boolean isEmpty() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public int size() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}
}
