package simulacro2;

import List.LinkedList;
import List.MyException;
import grafo.GrafoDin;
import grafo.GrafoTDA;
import queue.LinkedQueue;
import queue.Queue;

/*
 * SIMULACRO 2 - Ejercicio 3 (solución). Implementador de MapaSubte, USUARIO de GrafoDin.
 * Cada conexión (no dirigida) = dos aristas con el mismo peso (minutos).
 * alcanzablesEnParadas: BFS por niveles cortando en k. O(n^2) llamadas a existeArista como usuario.
 */
public class MapaSubte<E> {
	private GrafoTDA<E> grafo;
	private int cantidad;

	public MapaSubte() {
		grafo = new GrafoDin<E>();
		cantidad = 0;
	}

	private boolean existe(E e) {
		E[] vs = grafo.vertices();
		boolean esta = false;
		for (int i = 0; i < vs.length && vs[i] != null && !esta; i++)
			if (vs[i].equals(e))
				esta = true;
		return esta;
	}

	private void validar(E e) {
		if (!existe(e))
			throw new MyException("No existe la estación " + e);
	}

	public void agregarEstacion(E e) {
		if (existe(e))
			throw new MyException("Ya existe la estación " + e);
		grafo.agregarVertice(e);
		cantidad++;
	}

	public void conectar(E a, E b, int minutos) {
		validar(a);
		validar(b);
		if (a.equals(b))
			throw new MyException("No se puede conectar una estación consigo misma");
		if (minutos <= 0)
			throw new MyException("Minutos inválidos");
		if (grafo.existeArista(a, b))
			throw new MyException("Ya están conectadas");
		grafo.agregarArista(a, b, minutos);
		grafo.agregarArista(b, a, minutos);
	}

	public int tiempoDirecto(E a, E b) {
		validar(a);
		validar(b);
		if (!grafo.existeArista(a, b))
			throw new MyException(a + " y " + b + " no están conectadas directamente");
		return grafo.pesoArista(a, b);
	}

	public E masCercana(E a) {
		validar(a);
		E mejor = null;
		int mejorTiempo = 0;
		E[] vs = grafo.vertices();
		for (int i = 0; i < vs.length && vs[i] != null; i++) {
			E w = vs[i];
			if (grafo.existeArista(a, w)) {
				int t = grafo.pesoArista(a, w);
				if (mejor == null || t < mejorTiempo) {
					mejor = w;
					mejorTiempo = t;
				}
			}
		}
		return mejor;
	}

	public LinkedList<E> alcanzablesEnParadas(E a, int k) {
		validar(a);
		LinkedList<E> visitados = new LinkedList<E>();
		Queue<E> cola = new LinkedQueue<E>();
		Queue<Integer> dist = new LinkedQueue<Integer>();
		visitados.addLast(a);
		cola.enqueue(a);
		dist.enqueue(0);
		E[] vs = grafo.vertices();
		while (!cola.isEmpty()) {
			E actual = cola.dequeue();
			int d = dist.dequeue();
			if (d < k)
				for (int i = 0; i < vs.length && vs[i] != null; i++) {
					E w = vs[i];
					if (grafo.existeArista(actual, w) && !pertenece(visitados, w)) {
						visitados.addLast(w);
						cola.enqueue(w);
						dist.enqueue(d + 1);
					}
				}
		}
		visitados.removeFirst(); // saco a la estación de origen
		return visitados;
	}

	public int cantidadEstaciones() {
		return cantidad;
	}

	private static <E> boolean pertenece(LinkedList<E> l, E x) {
		boolean esta = false;
		l.First();
		while (!l.atEnd() && !esta) {
			if (l.getCurrent().equals(x))
				esta = true;
			else
				l.advance();
		}
		return esta;
	}
}
