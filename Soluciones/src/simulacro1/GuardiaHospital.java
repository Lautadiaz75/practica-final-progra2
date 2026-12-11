package simulacro1;

import List.LinkedList;
import List.MyException;
import Stack.LinkedStack;
import Stack.Stack;
import priorityQueue.LinkedPriorityQueue;
import priorityQueue.PriorityQueue;

/*
 * SIMULACRO 1 - Ejercicio 3 (solución).
 * - Espera: cola con prioridad de la cátedra (clave = urgencia). Su insert recorre mientras
 *   la clave del siguiente sea <= a la nueva, así que a igual urgencia queda DETRÁS: es FIFO entre iguales.
 * - Atendidos: pila (el último atendido queda al tope).
 */
public class GuardiaHospital<P> {
	private PriorityQueue<Integer, P> espera;
	private Stack<P> atendidos;

	public GuardiaHospital() {
		espera = new LinkedPriorityQueue<Integer, P>();
		atendidos = new LinkedStack<P>();
	}

	public void llegar(P paciente, int urgencia) {
		if (urgencia < 1 || urgencia > 5)
			throw new MyException("Urgencia inválida: " + urgencia);
		espera.insert(urgencia, paciente);
	}

	public P atender() {
		if (espera.isEmpty())
			throw new MyException("No hay pacientes esperando");
		P p = espera.removeMin().getValue();
		atendidos.push(p);
		return p;
	}

	public P ultimoAtendido() {
		P res = null;
		if (!atendidos.isEmpty())
			res = atendidos.top();
		return res;
	}

	/** Del más reciente al más antiguo. Copia: no expone ni destruye la pila. */
	public LinkedList<P> atendidos() {
		LinkedList<P> salida = new LinkedList<P>();
		Stack<P> aux = new LinkedStack<P>();
		while (!atendidos.isEmpty()) {
			P p = atendidos.pop();
			salida.addLast(p);
			aux.push(p);
		}
		while (!aux.isEmpty())
			atendidos.push(aux.pop());
		return salida;
	}

	public int cantidadEsperando() {
		return espera.size();
	}

	/** Como usuario de la cola con prioridad no puedo recorrerla: la vacío en una auxiliar y la reconstruyo. */
	public int esperandoConUrgencia(int u) {
		PriorityQueue<Integer, P> aux = new LinkedPriorityQueue<Integer, P>();
		int n = 0;
		while (!espera.isEmpty()) {
			priorityQueue.Entry<Integer, P> e = espera.removeMin();
			if (e.getKey() == u)
				n++;
			aux.insert(e.getKey(), e.getValue()); // salen en orden y entran en el mismo orden: se conserva el FIFO
		}
		espera = aux;
		return n;
	}
}
