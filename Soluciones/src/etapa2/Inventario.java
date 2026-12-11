package etapa2;

import List.LinkedList;
import List.MyException;
import avl.AVL;

/*
 * ETAPA 2 - Ejercicio 10: TDA Inventario<P> sobre el AVL de la cátedra
 * (mismo molde que la Agenda de turnos del parcial 2).
 *
 * Primero completá en avl/AVL.java (al final): obtener, maximo, piso y rango.
 * Acá sos USUARIO del AVL (solo sus métodos públicos) e IMPLEMENTADOR del Inventario.
 *
 *  agregar(p):         MyException si ya hay un producto con ese código.
 *                      (¡OJO! el insertar del AVL NO avisa: reemplaza en silencio)
 *  quitar(ref):        lo saca y devuelve el producto que estaba guardado. MyException si no existe.
 *  buscar(ref):        el producto guardado con ese código, o null.
 *  masAlto():          el de código más alto. MyException si está vacío.
 *  anteriorOIgual(ref): el de mayor código <= ref, o null. Sin recorrer todo el árbol.
 *  entre(a, b):        LinkedList NUEVA con los de código en [a, b], ordenados de menor a mayor.
 *  cantidad()
 *
 * Pista: el AVL necesita un Comparator, y el paquete avl no trae DefaultComparator:
 *        usá new abb.DefaultComparator<P>()
 */
public class Inventario<P extends Comparable<P>> {
	private AVL<P> arbol;

	public Inventario() {
		arbol = new AVL<P>(new abb.DefaultComparator<P>());
	}

	public void agregar(P p) {
		if (arbol.pertenece(p))
			throw new MyException("Ya existe un producto con el código de " + p);
		arbol.insertar(p);
	}

	public P quitar(P ref) {
		P eliminado = arbol.eliminar(ref);
		if (eliminado == null)
			throw new MyException("No existe el producto " + ref);
		return eliminado;
	}

	public P buscar(P ref) {
		return arbol.obtener(ref);
	}

	public P masAlto() {
		if (arbol.size() == 0)
			throw new MyException("Inventario vacío");
		return arbol.maximo();
	}

	public P anteriorOIgual(P ref) {
		return arbol.piso(ref);
	}

	public LinkedList<P> entre(P a, P b) {
		return arbol.rango(a, b);
	}

	public int cantidad() {
		return arbol.size();
	}
}
