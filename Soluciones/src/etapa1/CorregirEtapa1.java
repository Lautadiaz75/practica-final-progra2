package etapa1;

import static corrector.Check.*;

import List.LinkedList;
import Stack.LinkedStack;
import Stack.Stack;
import abb.DefaultComparator;
import abb.arbolBB;
import grafo.GrafoDin;
import grafo.GrafoEst;
import grafo.GrafoTDA;
import queue.LinkedQueue;
import queue.Queue;

/*
 * Corré este main (Run As > Java Application) para corregir la ETAPA 1.
 * No hace falta tocarlo. Si querés probar cosas tuyas, hacelo en otra clase.
 */
public class CorregirEtapa1 {

	public static void main(String[] args) {
		ej1();
		ej2();
		ej3();
		ej4();
		resumen();
	}

	// ---------------------------------------------------------------
	static Queue<Integer> cola(int... xs) {
		Queue<Integer> c = new LinkedQueue<Integer>();
		for (int x : xs) c.enqueue(x);
		return c;
	}
	static Stack<Integer> pila(int... xs) {
		Stack<Integer> p = new LinkedStack<Integer>();
		for (int x : xs) p.push(x);
		return p;
	}
	/** muestra la cola de frente a fondo, VACIÁNDOLA */
	static <E> String vaciar(Queue<E> c) {
		String s = "";
		while (!c.isEmpty()) s += (s.isEmpty() ? "" : " ") + c.dequeue();
		return "[" + s + "]";
	}
	/** muestra la pila de tope a fondo, VACIÁNDOLA */
	static <E> String vaciar(Stack<E> p) {
		String s = "";
		while (!p.isEmpty()) s += (s.isEmpty() ? "" : " ") + p.pop();
		return "[" + s + "]";
	}
	static LinkedList<Integer> nueva(int... xs) {
		LinkedList<Integer> l = new LinkedList<Integer>();
		for (int x : xs) l.addLast(x);
		return l;
	}

	// ---------------------------------------------------------------
	static void ej1() {
		titulo("Ej 1 - Pilas y colas como usuario (etapa1/UsuarioPilasColas.java)");
		Queue<Integer> c = cola(1, 2, 3, 4);
		probar("contar(cola 1 2 3 4) y cómo quedó la cola", () -> UsuarioPilasColas.contar(c) + " " + vaciar(c), "4 [1 2 3 4]");
		probar("contar(cola vacía)", () -> UsuarioPilasColas.contar(cola()), 0);

		Queue<Integer> c2 = cola(1, 2, 3);
		probar("invertir(cola 1 2 3)", () -> { UsuarioPilasColas.invertir(c2); return vaciar(c2); }, "[3 2 1]");

		Stack<Integer> p = pila(1, 2, 3);
		probar("fondo(pila con push 1,2,3) y cómo quedó la pila (tope->fondo)", () -> UsuarioPilasColas.fondo(p) + " " + vaciar(p), "1 [3 2 1]");
		probarError("fondo(pila vacía)", () -> UsuarioPilasColas.fondo(pila()));

		Queue<Integer> c3 = cola(1, 2, 1, 3, 1);
		probar("eliminarTodos(cola 1 2 1 3 1, 1)", () -> { UsuarioPilasColas.eliminarTodos(c3, 1); return vaciar(c3); }, "[2 3]");
		Queue<Integer> c4 = cola(5, 6);
		probar("eliminarTodos(cola 5 6, 9)", () -> { UsuarioPilasColas.eliminarTodos(c4, 9); return vaciar(c4); }, "[5 6]");

		Stack<Integer> p2 = pila(1, 2, 3);
		probar("copiar(pila 1,2,3) -> copia y original (tope->fondo)", () -> vaciar(UsuarioPilasColas.copiar(p2)) + " " + vaciar(p2), "[3 2 1] [3 2 1]");
	}

	static void ej2() {
		titulo("Ej 2 - Lista como implementador (List/LinkedList.java, al final)");
		LinkedList<Integer> l = nueva(1, 2, 3);
		probar("[1,2,3].contiene(2)", () -> l.contiene(2), true);
		probar("[1,2,3].contiene(9)", () -> l.contiene(9), false);
		probar("[].contiene(1)", () -> nueva().contiene(1), false);

		LinkedList<Integer> l2 = nueva(1, 2, 3);
		probar("[1,2,3].eliminar(1)  (el primero)", () -> { l2.eliminar(1); return lista(l2) + " size=" + l2.getSize(); }, "[2, 3] size=2");
		probar("[2,3].eliminar(3)  (el último)", () -> { l2.eliminar(3); return lista(l2) + " size=" + l2.getSize(); }, "[2] size=1");
		LinkedList<Integer> l3 = nueva(4, 5, 6);
		probar("[4,5,6].eliminar(5)  (uno del medio)", () -> { l3.eliminar(5); return lista(l3); }, "[4, 6]");
		probarError("[4,6].eliminar(9)  (no está)", () -> l3.eliminar(9));
		probarError("[].eliminar(1)  (vacía)", () -> nueva().eliminar(1));

		LinkedList<Integer> l4 = nueva(1, 2, 3, 4);
		probar("[1,2,3,4].invertir() y después addLast(0)", () -> { l4.invertir(); l4.addLast(0); return lista(l4) + " size=" + l4.getSize(); }, "[4, 3, 2, 1, 0] size=5");
		probar("[].invertir()", () -> { LinkedList<Integer> v = nueva(); v.invertir(); return lista(v); }, "[]");
	}

	static arbolBB<Integer> arbolParcial() {
		arbolBB<Integer> t = new arbolBB<Integer>(new DefaultComparator<Integer>());
		for (int x : new int[] { 20, 16, 64, 6, 18, 37, 78, 17, 50, 98, 60 })
			t.insertar(x);
		return t;
	}

	static void ej3() {
		titulo("Ej 3 - ABB recursivo (abb/arbolBB.java, al final)");
		arbolBB<Integer> t = arbolParcial();
		arbolBB<Integer> vacio = new arbolBB<Integer>(new DefaultComparator<Integer>());
		probar("minimo()", () -> t.minimo(), 6);
		probarError("minimo() de árbol vacío", () -> vacio.minimo());
		probar("contarHojas()", () -> t.contarHojas(), 4);
		probar("contarHojas() de árbol vacío", () -> vacio.contarHojas(), 0);
		probar("nivel(20)", () -> t.nivel(20), 0);
		probar("nivel(50)", () -> t.nivel(50), 3);
		probar("nivel(60)", () -> t.nivel(60), 4);
		probarError("nivel(99)  (no está)", () -> t.nivel(99));
		probar("altura()", () -> t.altura(), 4);
		probar("altura() de árbol vacío", () -> vacio.altura(), -1);
		probar("inordenLista()", () -> lista(t.inordenLista()), "[6, 16, 17, 18, 20, 37, 50, 60, 64, 78, 98]");
		probar("inordenLista() de árbol vacío", () -> lista(vacio.inordenLista()), "[]");
	}

	static GrafoTDA<String> red(GrafoTDA<String> g) {
		for (String v : new String[] { "Ana", "Beto", "Caro", "Dani", "Eva", "Fede", "Gabi", "Hugo" })
			g.agregarVertice(v);
		String[][] amistades = { { "Ana", "Beto" }, { "Ana", "Caro" }, { "Ana", "Eva" }, { "Beto", "Dani" },
				{ "Caro", "Dani" }, { "Caro", "Eva" }, { "Dani", "Gabi" }, { "Eva", "Fede" } };
		for (String[] a : amistades) {
			g.agregarArista(a[0], a[1], 1);
			g.agregarArista(a[1], a[0], 1);
		}
		return g;
	}

	static void ej4() {
		titulo("Ej 4 - Grafo como usuario (etapa1/UsuarioGrafo.java)");
		GrafoTDA<String> g = red(new GrafoDin<String>());
		probar("existeVertice(Ana)", () -> UsuarioGrafo.existeVertice(g, "Ana"), true);
		probar("existeVertice(Zoe)", () -> UsuarioGrafo.existeVertice(g, "Zoe"), false);
		probar("adyacentes(Ana)", () -> conjunto(UsuarioGrafo.adyacentes(g, "Ana")), "[Beto, Caro, Eva]");
		probar("adyacentes(Hugo)", () -> conjunto(UsuarioGrafo.adyacentes(g, "Hugo")), "[]");
		probarError("adyacentes(Zoe)  (no existe)", () -> UsuarioGrafo.adyacentes(g, "Zoe"));
		probar("gradoEntrada(Caro)", () -> UsuarioGrafo.gradoEntrada(g, "Caro"), 3);
		probar("amigosEnComun(Ana, Dani)", () -> conjunto(UsuarioGrafo.amigosEnComun(g, "Ana", "Dani")), "[Beto, Caro]");
		probar("amigosEnComun(Ana, Fede)", () -> conjunto(UsuarioGrafo.amigosEnComun(g, "Ana", "Fede")), "[Eva]");
		probar("amigosEnComun(Ana, Eva)", () -> conjunto(UsuarioGrafo.amigosEnComun(g, "Ana", "Eva")), "[Caro]");
		probar("amigosEnComun(Ana, Gabi)", () -> conjunto(UsuarioGrafo.amigosEnComun(g, "Ana", "Gabi")), "[]");
		probarError("amigosEnComun(Ana, Zoe)", () -> UsuarioGrafo.amigosEnComun(g, "Ana", "Zoe"));
		probar("sugerencias(Ana)", () -> conjunto(UsuarioGrafo.sugerencias(g, "Ana")), "[Dani, Fede]");
		probar("sugerencias(Gabi)", () -> conjunto(UsuarioGrafo.sugerencias(g, "Gabi")), "[Beto, Caro]");
		probar("sugerencias(Dani)", () -> conjunto(UsuarioGrafo.sugerencias(g, "Dani")), "[Ana, Eva]");
		probar("sugerencias(Hugo)", () -> conjunto(UsuarioGrafo.sugerencias(g, "Hugo")), "[]");
		probarError("sugerencias(Zoe)", () -> UsuarioGrafo.sugerencias(g, "Zoe"));

		// Lo mismo con la matriz: tiene que andar igual (si respetaste el vs[i] != null)
		GrafoEst<String> ge = new GrafoEst<String>();
		ge.inicializarGrafo();   // ¡GrafoEst no tiene constructor! Sin esto: NullPointerException
		red(ge);
		probar("[GrafoEst] sugerencias(Ana)", () -> conjunto(UsuarioGrafo.sugerencias(ge, "Ana")), "[Dani, Fede]");
		probar("[GrafoEst] existeVertice(Zoe)", () -> UsuarioGrafo.existeVertice(ge, "Zoe"), false);
	}
}
