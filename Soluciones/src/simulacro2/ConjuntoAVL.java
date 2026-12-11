package simulacro2;

import List.LinkedList;
import avl.AVL;

/*
 * SIMULACRO 2 - Ejercicio 2 (solución). Conjunto implementado sobre el AVL de la cátedra.
 * Necesita el método inorden() agregado al AVL (como usuario no se puede recorrer el árbol).
 * Órdenes: agregar/sacar/pertenece O(log n). elementos O(n) (+ addLast).
 * union/interseccion: O((n + m) log(n + m)) por las inserciones.
 */
public class ConjuntoAVL<E extends Comparable<E>> {
	private AVL<E> arbol;

	public ConjuntoAVL() {
		arbol = new AVL<E>(new abb.DefaultComparator<E>());
	}

	/** false si ya estaba (el insertar del AVL no avisa: hay que preguntar antes). */
	public boolean agregar(E x) {
		boolean agregado = false;
		if (!arbol.pertenece(x)) {
			arbol.insertar(x);
			agregado = true;
		}
		return agregado;
	}

	public boolean sacar(E x) {
		return arbol.eliminar(x) != null;
	}

	public boolean pertenece(E x) {
		return arbol.pertenece(x);
	}

	public int cantidad() {
		return arbol.size();
	}

	public LinkedList<E> elementos() {
		return arbol.inorden();
	}

	public ConjuntoAVL<E> union(ConjuntoAVL<E> otro) {
		ConjuntoAVL<E> res = new ConjuntoAVL<E>();
		agregarTodos(res, this.elementos());
		agregarTodos(res, otro.elementos());
		return res;
	}

	public ConjuntoAVL<E> interseccion(ConjuntoAVL<E> otro) {
		ConjuntoAVL<E> res = new ConjuntoAVL<E>();
		LinkedList<E> mios = this.elementos();
		mios.First();
		while (!mios.atEnd()) {
			if (otro.pertenece(mios.getCurrent()))
				res.agregar(mios.getCurrent());
			mios.advance();
		}
		return res;
	}

	private static <E extends Comparable<E>> void agregarTodos(ConjuntoAVL<E> c, LinkedList<E> l) {
		l.First();
		while (!l.atEnd()) {
			c.agregar(l.getCurrent());
			l.advance();
		}
	}
}
