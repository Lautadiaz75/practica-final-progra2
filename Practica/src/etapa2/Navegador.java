package etapa2;

import List.LinkedList;
import List.MyException;
import Stack.LinkedStack;
import Stack.Stack;

/*
 * ETAPA 2 - Ejercicio 7: TDA Navegador<P> (P = página). Mismo estilo que la playlist del parcial 1.
 *
 *  visitar(P p): la página actual (si hay) va al historial de "atrás"; p pasa a ser la actual;
 *                y se BORRA todo lo de "adelante" (como en un navegador real).
 *  atras():      la actual va a "adelante"; la última de "atrás" pasa a ser la actual; la devuelve.
 *                MyException si no hay nada atrás.
 *  adelante():   lo inverso. MyException si no hay nada adelante.
 *  actual():     la página actual (null si todavía no se visitó ninguna).
 *  historialAtras(): LinkedList NUEVA con las páginas de "atrás", de la MÁS RECIENTE a la más vieja.
 *                    (no exponer la estructura interna y no destruirla)
 *  cantidadAdelante()
 *
 * Pista: ¿qué estructura es "atrás"? ¿Y "adelante"? (¿LIFO o FIFO?)
 *
 * Ejemplo: visitar a, b, c -> actual c ; atras -> b ; atras -> a ; atras -> error ;
 *          adelante -> b ; visitar d -> cantidadAdelante 0 ; historialAtras = [b, a]
 */
public class Navegador<P> {
	
	private LinkedStack<P> atras;
	private LinkedStack<P> adelante;
	private P actual;

	public Navegador() {
		
		atras = new LinkedStack<>();
		adelante = new LinkedStack<>();
		actual = null;
	}

	public void visitar(P p) {
		if (actual != null ) { atras.push(actual); }
		actual = p;
		while (!adelante.isEmpty()) {
			adelante.pop();
		}
	}

	public P atras() {
		if ( atras.isEmpty() ) { throw new MyException("error"); }
		else {
			adelante.push(actual);
			actual = atras.pop();
		}
		return actual;
	}

	public P adelante() {
		if ( adelante.isEmpty() ) { throw new MyException("error"); }
		else {
			atras.push(actual);
			actual = adelante.pop();
		}
		return actual;
	}

	public P actual() {
		return actual;
	}

	public LinkedList<P> historialAtras() {
		LinkedList<P> resultado = new LinkedList<>();
		LinkedStack<P> aux = new LinkedStack<>();
		while ( !atras.isEmpty() ) {
			P p = atras.pop();
			resultado.addLast(p);
			aux.push(p);
		}
		while (!aux.isEmpty()) {
			atras.push(aux.pop());
		}
		return resultado;
	}

	public int cantidadAdelante() {
		return adelante.size();
	}
}
