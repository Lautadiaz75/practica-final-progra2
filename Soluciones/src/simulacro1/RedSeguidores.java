package simulacro1;

import List.LinkedList;
import List.MyException;
import grafo.GrafoTDA;

/*
 * SIMULACRO 1 - Ejercicio 2 (solución). Usuario del TDA Grafo; grafo DIRIGIDO: v -> w = "v sigue a w".
 * Diseño: seguidos() es la base; mutuos y recomendados la reutilizan (no se duplica lógica).
 * Orden (n = vértices, como usuario cada existeArista de GrafoDin cuesta O(n + grado)):
 *   seguidos / seguidores: n llamadas a existeArista.
 *   recomendados: para cada seguido s (a lo sumo n) recorro los n vértices -> O(n^2) llamadas,
 *   más el control de repetidos sobre la lista de salida.
 */
public class RedSeguidores {

	private static <E> void validar(GrafoTDA<E> g, E v) {
		E[] vs = g.vertices();
		boolean esta = false;
		for (int i = 0; i < vs.length && vs[i] != null && !esta; i++)
			if (vs[i].equals(v))
				esta = true;
		if (!esta)
			throw new MyException("No existe el usuario " + v);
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

	/** A quiénes sigue v (v -> w). */
	public static <E> LinkedList<E> seguidos(GrafoTDA<E> g, E v) {
		validar(g, v);
		LinkedList<E> salida = new LinkedList<E>();
		E[] vs = g.vertices();
		for (int i = 0; i < vs.length && vs[i] != null; i++)
			if (g.existeArista(v, vs[i]))
				salida.addLast(vs[i]);
		return salida;
	}

	/** Quiénes siguen a v (u -> v). */
	public static <E> LinkedList<E> seguidores(GrafoTDA<E> g, E v) {
		validar(g, v);
		LinkedList<E> salida = new LinkedList<E>();
		E[] vs = g.vertices();
		for (int i = 0; i < vs.length && vs[i] != null; i++)
			if (g.existeArista(vs[i], v))
				salida.addLast(vs[i]);
		return salida;
	}

	/** Los que v sigue y que también lo siguen a v. */
	public static <E> LinkedList<E> mutuos(GrafoTDA<E> g, E v) {
		LinkedList<E> seg = seguidos(g, v);
		LinkedList<E> salida = new LinkedList<E>();
		seg.First();
		while (!seg.atEnd()) {
			E w = seg.getCurrent();
			if (g.existeArista(w, v))
				salida.addLast(w);
			seg.advance();
		}
		return salida;
	}

	/** Seguidos de mis seguidos, que no soy yo y que todavía no sigo. Sin repetidos. */
	public static <E> LinkedList<E> recomendados(GrafoTDA<E> g, E v) {
		LinkedList<E> seg = seguidos(g, v);
		LinkedList<E> salida = new LinkedList<E>();
		E[] vs = g.vertices();
		seg.First();
		while (!seg.atEnd()) {
			E s = seg.getCurrent();
			for (int i = 0; i < vs.length && vs[i] != null; i++) {
				E w = vs[i];
				if (g.existeArista(s, w) && !w.equals(v) && !g.existeArista(v, w) && !pertenece(salida, w))
					salida.addLast(w);
			}
			seg.advance();
		}
		return salida;
	}
}
