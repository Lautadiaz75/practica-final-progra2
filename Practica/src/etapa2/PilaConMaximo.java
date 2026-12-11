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

	private LinkedStack<E> datos;
	private LinkedStack<E> maximos;

	public PilaConMaximo() {
		datos = new LinkedStack<>();
		maximos = new LinkedStack<>();
	}

	public void push(E x) {
		datos.push(x);
		if (maximos.isEmpty()) { maximos.push(x); }
		else if ( x.compareTo(maximos.top()) >= 0) { maximos.push(x); }
	}

	public E pop() {
		E p = datos.pop();
		if ( p.equals(maximos.top()) ){ maximos.pop(); }
		return p;
	}

	public E top() {
		return datos.top();
	}

	public E max() {
		return maximos.top();
	}

	public boolean isEmpty() {
		return datos.isEmpty();
	}

	public int size() {
		return datos.size();
	}
}
