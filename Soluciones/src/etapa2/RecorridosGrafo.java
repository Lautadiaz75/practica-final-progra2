package etapa2;

import List.LinkedList;
import List.MyException;
import etapa1.UsuarioGrafo;
import grafo.GrafoTDA;
import queue.LinkedQueue;
import queue.Queue;

/*
 * ETAPA 2 - Ejercicio 9: recorridos de grafos (BFS) como USUARIO del TDA.
 * Solo operaciones de GrafoTDA + estructuras de la cátedra. MyException si un vértice no existe
 * (podés reusar etapa1.UsuarioGrafo.existeVertice).
 *
 * Grafo DIRIGIDO de prueba:   6 -> 1 -> 2 -> 4 -> 5        7 (aislado)
 *                                  1 -> 3 -> 4
 *
 * Pista BFS: una COLA de pendientes + una lista de VISITADOS.
 *   marcar el origen y encolarlo; mientras la cola no esté vacía: sacar v; para cada w de
 *   vertices() con existeArista(v, w) que no esté visitado -> marcarlo y encolarlo.
 *   Marcá al ENCOLAR (no al sacar) así nadie entra dos veces a la cola.
 * Pista distancia: BFS "por niveles": encolá junto a cada vértice su distancia
 *   (una segunda cola de Integer que avanza a la par).
 */
public class RecorridosGrafo {

	/** Todos los vértices alcanzables desde v (sin incluir a v). El orden no importa. */
	public static <E> LinkedList<E> alcanzables(GrafoTDA<E> g, E v) {
		if (!UsuarioGrafo.existeVertice(g, v))
			throw new MyException("No existe el vértice " + v);
		LinkedList<E> visitados = new LinkedList<E>();
		Queue<E> cola = new LinkedQueue<E>();
		visitados.addLast(v);
		cola.enqueue(v);
		E[] vs = g.vertices();
		while (!cola.isEmpty()) {
			E actual = cola.dequeue();
			for (int i = 0; i < vs.length && vs[i] != null; i++) {
				E w = vs[i];
				if (g.existeArista(actual, w) && !pertenece(visitados, w)) {
					visitados.addLast(w);
					cola.enqueue(w);
				}
			}
		}
		visitados.removeFirst(); // saco a v
		return visitados;
	}

	/** true si hay un camino (de 0 o más aristas) de a hasta b. */
	public static <E> boolean hayCamino(GrafoTDA<E> g, E a, E b) {
		return distancia(g, a, b) >= 0;
	}

	/** Cantidad MÍNIMA de aristas para ir de a hasta b; 0 si a == b; -1 si no se puede. */
	public static <E> int distancia(GrafoTDA<E> g, E a, E b) {
		if (!UsuarioGrafo.existeVertice(g, a) || !UsuarioGrafo.existeVertice(g, b))
			throw new MyException("Algún vértice no existe");
		LinkedList<E> visitados = new LinkedList<E>();
		Queue<E> cola = new LinkedQueue<E>();
		Queue<Integer> distancias = new LinkedQueue<Integer>();
		visitados.addLast(a);
		cola.enqueue(a);
		distancias.enqueue(0);
		E[] vs = g.vertices();
		int resultado = -1;
		while (!cola.isEmpty() && resultado == -1) {
			E actual = cola.dequeue();
			int d = distancias.dequeue();
			if (actual.equals(b))
				resultado = d;
			else
				for (int i = 0; i < vs.length && vs[i] != null; i++) {
					E w = vs[i];
					if (g.existeArista(actual, w) && !pertenece(visitados, w)) {
						visitados.addLast(w);
						cola.enqueue(w);
						distancias.enqueue(d + 1);
					}
				}
		}
		return resultado;
	}

	// recorre la lista como usuario (cursor). Sin return adentro del while: bandera.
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
