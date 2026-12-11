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
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	/** true si hay un camino (de 0 o más aristas) de a hasta b. */
	public static <E> boolean hayCamino(GrafoTDA<E> g, E a, E b) {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	/** Cantidad MÍNIMA de aristas para ir de a hasta b; 0 si a == b; -1 si no se puede. */
	public static <E> int distancia(GrafoTDA<E> g, E a, E b) {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

}
