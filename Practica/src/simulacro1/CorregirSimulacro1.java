package simulacro1;

import static corrector.Check.*;

import List.LinkedList;
import grafo.GrafoDin;
import grafo.GrafoTDA;

/*
 * Corrector del SIMULACRO 1. Copialo a src/simulacro1/ recién cuando hayas terminado
 * (si no compila es porque algún nombre/firma no coincide con el enunciado).
 */
public class CorregirSimulacro1 {

	public static void main(String[] args) {
		ej1();
		ej2();
		ej3();
		resumen();
	}

	static LinkedList<Integer> nueva(int... xs) {
		LinkedList<Integer> l = new LinkedList<Integer>();
		for (int x : xs) l.addLast(x);
		return l;
	}

	static void ej1() {
		titulo("Ej 1 - LinkedList: eliminarRepetidos, sublista, esCapicua");
		LinkedList<Integer> l = nueva(1, 2, 1, 3, 2, 2, 4);
		probar("[1,2,1,3,2,2,4].eliminarRepetidos()", () -> { l.eliminarRepetidos(); return lista(l) + " size=" + l.getSize(); }, "[1, 2, 3, 4] size=4");
		LinkedList<Integer> l2 = nueva(7, 7, 7);
		probar("[7,7,7].eliminarRepetidos()", () -> { l2.eliminarRepetidos(); return lista(l2) + " size=" + l2.getSize(); }, "[7] size=1");
		probar("[].eliminarRepetidos()", () -> { LinkedList<Integer> v = nueva(); v.eliminarRepetidos(); return lista(v); }, "[]");
		LinkedList<Integer> l3 = nueva(10, 20, 30, 40, 50);
		probar("[10..50].sublista(1, 3)", () -> lista(l3.sublista(1, 3)), "[20, 30, 40]");
		probar("[10..50].sublista(0, 0)", () -> lista(l3.sublista(0, 0)), "[10]");
		probar("  ...la original no cambió", () -> lista(l3), "[10, 20, 30, 40, 50]");
		probarError("sublista(3, 1)", () -> l3.sublista(3, 1));
		probarError("sublista(-1, 2)", () -> l3.sublista(-1, 2));
		probarError("sublista(2, 5)", () -> l3.sublista(2, 5));
		probar("[1,2,3,2,1].esCapicua()", () -> nueva(1, 2, 3, 2, 1).esCapicua(), true);
		probar("[1,2,2,1].esCapicua()", () -> nueva(1, 2, 2, 1).esCapicua(), true);
		probar("[1,2,3].esCapicua()", () -> nueva(1, 2, 3).esCapicua(), false);
		probar("[].esCapicua()", () -> nueva().esCapicua(), true);
	}

	static void ej2() {
		titulo("Ej 2 - RedSeguidores (grafo dirigido)");
		GrafoTDA<String> g = new GrafoDin<String>();
		for (String v : new String[] { "Ana", "Beto", "Caro", "Dani", "Eva", "Fede", "Gabi" })
			g.agregarVertice(v);
		String[][] sigue = { { "Ana", "Beto" }, { "Ana", "Caro" }, { "Beto", "Ana" }, { "Beto", "Dani" },
				{ "Caro", "Dani" }, { "Caro", "Eva" }, { "Dani", "Ana" }, { "Eva", "Fede" }, { "Fede", "Caro" } };
		for (String[] a : sigue)
			g.agregarArista(a[0], a[1], 1);
		probar("seguidores(Ana)", () -> conjunto(RedSeguidores.seguidores(g, "Ana")), "[Beto, Dani]");
		probar("seguidores(Caro)", () -> conjunto(RedSeguidores.seguidores(g, "Caro")), "[Ana, Fede]");
		probar("seguidores(Gabi)", () -> conjunto(RedSeguidores.seguidores(g, "Gabi")), "[]");
		probar("mutuos(Ana)", () -> conjunto(RedSeguidores.mutuos(g, "Ana")), "[Beto]");
		probar("mutuos(Caro)", () -> conjunto(RedSeguidores.mutuos(g, "Caro")), "[]");
		probar("recomendados(Ana)", () -> conjunto(RedSeguidores.recomendados(g, "Ana")), "[Dani, Eva]");
		probar("recomendados(Eva)", () -> conjunto(RedSeguidores.recomendados(g, "Eva")), "[Caro]");
		probar("recomendados(Dani)", () -> conjunto(RedSeguidores.recomendados(g, "Dani")), "[Beto, Caro]");
		probar("recomendados(Gabi)", () -> conjunto(RedSeguidores.recomendados(g, "Gabi")), "[]");
		probarError("seguidores(Zoe)", () -> RedSeguidores.seguidores(g, "Zoe"));
		probarError("recomendados(Zoe)", () -> RedSeguidores.recomendados(g, "Zoe"));
	}

	static void ej3() {
		titulo("Ej 3 - GuardiaHospital");
		GuardiaHospital<String> h = new GuardiaHospital<String>();
		probar("ultimoAtendido() al empezar", () -> h.ultimoAtendido(), null);
		probarError("atender() sin pacientes", () -> h.atender());
		probarError("llegar(X, 9)  (urgencia inválida)", () -> h.llegar("X", 9));
		probarError("llegar(X, 0)  (urgencia inválida)", () -> h.llegar("X", 0));
		probar("llegan Ana 3, Beto 1, Caro 3, Dani 2, Eva 1 -> cantidadEsperando()", () -> {
			h.llegar("Ana", 3); h.llegar("Beto", 1); h.llegar("Caro", 3); h.llegar("Dani", 2); h.llegar("Eva", 1);
			return h.cantidadEsperando();
		}, 5);
		probar("esperandoConUrgencia(3)", () -> h.esperandoConUrgencia(3), 2);
		probar("esperandoConUrgencia(4)", () -> h.esperandoConUrgencia(4), 0);
		probar("atender()  (urgencia 1, llegó primero)", () -> h.atender(), "Beto");
		probar("atender()", () -> h.atender(), "Eva");
		probar("ultimoAtendido()", () -> h.ultimoAtendido(), "Eva");
		probar("atendidos()", () -> lista(h.atendidos()), "[Eva, Beto]");
		probar("  ...no se destruyó: atendidos() otra vez", () -> lista(h.atendidos()), "[Eva, Beto]");
		probar("cantidadEsperando()", () -> h.cantidadEsperando(), 3);
		probar("atender() x3", () -> h.atender() + " " + h.atender() + " " + h.atender(), "Dani Ana Caro");
		probarError("atender() vacía", () -> h.atender());
		probar("atendidos()", () -> lista(h.atendidos()), "[Caro, Ana, Dani, Eva, Beto]");
	}
}
