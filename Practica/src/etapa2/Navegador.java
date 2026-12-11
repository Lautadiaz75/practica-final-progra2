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
	// TODO: completar

	public Navegador() {
		// TODO: completar
	}

	public void visitar(P p) {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public P atras() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public P adelante() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public P actual() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public LinkedList<P> historialAtras() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}

	public int cantidadAdelante() {
		throw new RuntimeException("PENDIENTE"); // <- borrá esta línea y escribí tu código
	}
}
