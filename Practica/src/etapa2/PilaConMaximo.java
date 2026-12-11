package etapa2;

import List.MyException;
import Stack.LinkedStack;
import Stack.Stack;

/*
 * ETAPA 2 - Ejercicio 5: Pila con máximo (primo hermano del MinStack del parcial 1).
 *
 * Una pila común (LIFO) que además responde max() = el mayor elemento que hay en la pila,
 * en O(1) (¡sin recorrer!). Todas las operaciones en O(1).
 * Usá SOLO pilas de la cátedra (LinkedStack). MyException si está vacía.
 *
 * Pista: dos pilas. Una con los datos y otra donde guardás "el máximo hasta acá".
 *        ¿Qué pasa con los repetidos? (push 5, push 5, pop -> el max sigue siendo 5)
 *
 * Ejemplo: push 3,1,5,5,2 -> max 5 ; pop (2) -> max 5 ; pop (5) -> max 5 ; pop (5) -> max 3
 */
public class PilaConMaximo<E extends Comparable<E>> implements Stack<E> {
	// TODO: completar

	public PilaConMaximo() {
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

	public E max() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public boolean isEmpty() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public int size() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}
}
