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
	private Stack<E> datos;
	private Stack<E> maximos; // tope = máximo actual

	public PilaConMaximo() {
		datos = new LinkedStack<E>();
		maximos = new LinkedStack<E>();
	}

	public void push(E x) {
		datos.push(x);
		if (maximos.isEmpty() || x.compareTo(maximos.top()) >= 0) // >= para soportar repetidos
			maximos.push(x);
	}

	public E pop() {
		if (datos.isEmpty())
			throw new MyException("Pila vacía");
		E x = datos.pop();
		if (x.compareTo(maximos.top()) == 0)
			maximos.pop();
		return x;
	}

	public E top() {
		if (datos.isEmpty())
			throw new MyException("Pila vacía");
		return datos.top();
	}

	public E max() {
		if (maximos.isEmpty())
			throw new MyException("Pila vacía: no hay máximo");
		return maximos.top();
	}

	public boolean isEmpty() {
		return datos.isEmpty();
	}

	public int size() {
		return datos.size();
	}
}
