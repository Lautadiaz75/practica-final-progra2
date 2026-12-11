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

	private LinkedQueue<E> cola1;
	private LinkedQueue<E> cola2;

	public PilaConColas() {
		cola1 = new LinkedQueue<>();
		cola2 = new LinkedQueue<>();
	}

	public void push(E x) {
		if( cola1.isEmpty() ) { cola1.enqueue(x);
			while (!cola2.isEmpty()) {
				cola1.enqueue(cola2.dequeue());
			}
		 }
		else { cola2.enqueue(x);
			while (!cola1.isEmpty()) {
				cola2.enqueue(cola1.dequeue());
			}
		 }

	}

	public E pop() {
		if ( cola1.isEmpty() ){
			return cola2.dequeue();
		}
		else { return cola1.dequeue(); }
	}

	public E top() {
		if ( cola1.isEmpty() ){
			return cola2.front();
		}
		else return cola1.front();
	}

	public boolean isEmpty() {
		if ( cola1.isEmpty() ) { return cola2.isEmpty(); }
		else return cola1.isEmpty();
	}

	public int size() {
		if ( cola1.isEmpty() ) { return cola2.size(); }
		else return cola1.size();
	}
}
