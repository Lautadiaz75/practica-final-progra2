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

		if (!UsuarioGrafo.existeVertice(g, v)) { throw new MyException("No existe el vertice"); }

		LinkedQueue<E> pendientes = new LinkedQueue<>();
		LinkedList<E> visitados = new LinkedList<>();

		visitados.addLast(v);
		pendientes.enqueue(v);

		while ( !pendientes.isEmpty() ) {
			E actual = pendientes.dequeue();

			E[] vs = g.vertices();
			int i = 0;
			while (i < vs.length && vs[i] != null) {
				E w = vs[i];
				if( g.existeArista(actual, w) && !visitados.contiene(w) ){
					visitados.addLast(w);
					pendientes.enqueue(w);
				}
				i++;
			}
		}
		visitados.eliminar(v);
		return visitados;

	}

	/** true si hay un camino (de 0 o más aristas) de a hasta b. */
	public static <E> boolean hayCamino(GrafoTDA<E> g, E a, E b) {
		if ( !UsuarioGrafo.existeVertice(g, b) || !UsuarioGrafo.existeVertice(g, a)) { throw new MyException("No existe el vertice"); }
		if ( a.equals(b) ) { return true; }
		return alcanzables(g, a).contiene(b);
	}

	/** Cantidad MÍNIMA de aristas para ir de a hasta b; 0 si a == b; -1 si no se puede. */
	public static <E> int distancia(GrafoTDA<E> g, E a, E b) {
		if (!UsuarioGrafo.existeVertice(g, a) || !UsuarioGrafo.existeVertice(g, b)) {
    		throw new MyException("No existe el vertice");
		}
		if (a.equals(b)) { return 0; }

		LinkedQueue<E> pendientes = new LinkedQueue<>();
		LinkedQueue<Integer> distancias = new LinkedQueue<>(); 
		LinkedList<E> visitados = new LinkedList<>();

		visitados.addLast(a);
		pendientes.enqueue(a);
		distancias.enqueue(0);

		while (!pendientes.isEmpty()) {
			E actual = pendientes.dequeue();
			int d = distancias.dequeue();
			E[] vs = g.vertices();
			int i = 0;
			while (i < vs.length && vs[i] != null) {
				E w = vs[i];
				if (g.existeArista(actual, w) && !visitados.contiene(w)){
					if (w.equals(b)){return d+1; }
					visitados.addLast(w);
					pendientes.enqueue(w);
					distancias.enqueue(d+1);
				}
				i++;
			}
		}
		return -1;

	}

}
