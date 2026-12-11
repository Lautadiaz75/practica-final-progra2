package etapa2;

import static corrector.Check.*;

import abb.DefaultComparator;
import abb.arbolBB;
import grafo.GrafoDin;
import grafo.GrafoTDA;

/* Corré este main para corregir la ETAPA 2. */
public class CorregirEtapa2 {

	public static void main(String[] args) {
		ej5();
		ej6();
		ej7();
		ej8();
		ej9();
		ej10();
		resumen();
	}

	static void ej5() {
		titulo("Ej 5 - PilaConMaximo");
		PilaConMaximo<Integer> p = new PilaConMaximo<Integer>();
		probarError("max() con la pila vacía", () -> p.max());
		probarError("pop() con la pila vacía", () -> p.pop());
		probar("push 3,1,5,5,2 -> max()", () -> { p.push(3); p.push(1); p.push(5); p.push(5); p.push(2); return p.max(); }, 5);
		probar("size()", () -> p.size(), 5);
		probar("pop()", () -> p.pop(), 2);
		probar("max()", () -> p.max(), 5);
		probar("pop() y max()", () -> p.pop() + " " + p.max(), "5 5");
		probar("pop() y max()  (se fue el último 5)", () -> p.pop() + " " + p.max(), "5 3");
		probar("top()", () -> p.top(), 1);
		probar("pop(), pop(), isEmpty()", () -> p.pop() + " " + p.pop() + " " + p.isEmpty(), "1 3 true");
	}

	static void ej6() {
		titulo("Ej 6 - PilaConColas");
		PilaConColas<Integer> p = new PilaConColas<Integer>();
		probar("isEmpty() al crearla", () -> p.isEmpty(), true);
		probar("push 1,2,3 -> pop()", () -> { p.push(1); p.push(2); p.push(3); return p.pop(); }, 3);
		probar("top()", () -> p.top(), 2);
		probar("push 4 -> pop()", () -> { p.push(4); return p.pop(); }, 4);
		probar("pop()", () -> p.pop(), 2);
		probar("size()", () -> p.size(), 1);
		probar("pop()", () -> p.pop(), 1);
		probarError("pop() con la pila vacía", () -> p.pop());
		probarError("top() con la pila vacía", () -> p.top());
	}

	static void ej7() {
		titulo("Ej 7 - Navegador");
		Navegador<String> n = new Navegador<String>();
		probar("actual() al empezar", () -> n.actual(), null);
		probarError("atras() sin historial", () -> n.atras());
		probar("visitar a,b,c -> actual()", () -> { n.visitar("a"); n.visitar("b"); n.visitar("c"); return n.actual(); }, "c");
		probar("historialAtras()", () -> lista(n.historialAtras()), "[b, a]");
		probar("  ...y no lo destruyó: historialAtras() otra vez", () -> lista(n.historialAtras()), "[b, a]");
		probar("atras()", () -> n.atras(), "b");
		probar("atras()", () -> n.atras(), "a");
		probarError("atras() (ya no hay)", () -> n.atras());
		probar("cantidadAdelante()", () -> n.cantidadAdelante(), 2);
		probar("adelante()", () -> n.adelante(), "b");
		probar("visitar d -> cantidadAdelante()", () -> { n.visitar("d"); return n.cantidadAdelante(); }, 0);
		probar("historialAtras()", () -> lista(n.historialAtras()), "[b, a]");
		probarError("adelante() (se borró al visitar)", () -> n.adelante());
	}

	static void ej8() {
		titulo("Ej 8 - ABB: maximo, contarEnRango, sucesor, porNiveles (abb/arbolBB.java)");
		arbolBB<Integer> t = new arbolBB<Integer>(new DefaultComparator<Integer>());
		for (int x : new int[] { 20, 16, 64, 6, 18, 37, 78, 17, 50, 98, 60 })
			t.insertar(x);
		arbolBB<Integer> vacio = new arbolBB<Integer>(new DefaultComparator<Integer>());
		probar("maximo()", () -> t.maximo(), 98);
		probarError("maximo() de árbol vacío", () -> vacio.maximo());
		probar("contarEnRango(17, 60)", () -> t.contarEnRango(17, 60), 6);
		probar("contarEnRango(19, 36)", () -> t.contarEnRango(19, 36), 1);
		probar("contarEnRango(0, 100)", () -> t.contarEnRango(0, 100), 11);
		probar("contarEnRango(99, 200)", () -> t.contarEnRango(99, 200), 0);
		probar("sucesor(20)", () -> t.sucesor(20), 37);
		probar("sucesor(18)", () -> t.sucesor(18), 20);
		probar("sucesor(19)  (no está en el árbol)", () -> t.sucesor(19), 20);
		probar("sucesor(5)", () -> t.sucesor(5), 6);
		probar("sucesor(98)", () -> t.sucesor(98), null);
		probar("porNiveles()", () -> t.porNiveles(), "20 16 64 6 18 37 78 17 50 98 60");
		probar("porNiveles() de árbol vacío", () -> vacio.porNiveles(), "");
	}

	static void ej9() {
		titulo("Ej 9 - BFS: alcanzables, hayCamino, distancia");
		GrafoTDA<Integer> g = new GrafoDin<Integer>();
		for (int v = 1; v <= 7; v++)
			g.agregarVertice(v);
		int[][] aristas = { { 1, 2 }, { 1, 3 }, { 2, 4 }, { 3, 4 }, { 4, 5 }, { 6, 1 } };
		for (int[] a : aristas)
			g.agregarArista(a[0], a[1], 1);
		probar("alcanzables(1)", () -> conjunto(RecorridosGrafo.alcanzables(g, 1)), "[2, 3, 4, 5]");
		probar("alcanzables(5)", () -> conjunto(RecorridosGrafo.alcanzables(g, 5)), "[]");
		probar("alcanzables(6)", () -> conjunto(RecorridosGrafo.alcanzables(g, 6)), "[1, 2, 3, 4, 5]");
		probarError("alcanzables(99)", () -> RecorridosGrafo.alcanzables(g, 99));
		probar("hayCamino(1, 5)", () -> RecorridosGrafo.hayCamino(g, 1, 5), true);
		probar("hayCamino(5, 1)", () -> RecorridosGrafo.hayCamino(g, 5, 1), false);
		probar("hayCamino(7, 7)", () -> RecorridosGrafo.hayCamino(g, 7, 7), true);
		probar("distancia(1, 5)", () -> RecorridosGrafo.distancia(g, 1, 5), 3);
		probar("distancia(6, 4)", () -> RecorridosGrafo.distancia(g, 6, 4), 3);
		probar("distancia(1, 1)", () -> RecorridosGrafo.distancia(g, 1, 1), 0);
		probar("distancia(1, 6)", () -> RecorridosGrafo.distancia(g, 1, 6), -1);
		probarError("distancia(1, 99)", () -> RecorridosGrafo.distancia(g, 1, 99));
		// con un ciclo, para ver que no se cuelga
		g.agregarArista(5, 1, 1);
		probar("con arista 5->1: alcanzables(4)", () -> conjunto(RecorridosGrafo.alcanzables(g, 4)), "[1, 2, 3, 5]");
		probar("con arista 5->1: distancia(5, 4)", () -> RecorridosGrafo.distancia(g, 5, 4), 3);
	}

	static Producto ref(int codigo) {
		return new Producto(codigo, "");
	}

	static void ej10() {
		titulo("Ej 10 - Inventario sobre AVL (etapa2/Inventario.java + avl/AVL.java)");
		Inventario<Producto> inv = new Inventario<Producto>();
		probarError("masAlto() vacío", () -> inv.masAlto());
		probar("agregar 105,230,120,300,180,150 -> cantidad()", () -> {
			inv.agregar(new Producto(105, "Yerba"));
			inv.agregar(new Producto(230, "Café"));
			inv.agregar(new Producto(120, "Azúcar"));
			inv.agregar(new Producto(300, "Té"));
			inv.agregar(new Producto(180, "Arroz"));
			inv.agregar(new Producto(150, "Fideos"));
			return inv.cantidad();
		}, 6);
		probarError("agregar(120 Otro)  (código repetido)", () -> inv.agregar(new Producto(120, "Otro")));
		probar("  ...y no pisó al Azúcar: buscar(120)", () -> inv.buscar(ref(120)), "120 Azúcar");
		probar("buscar(230)", () -> inv.buscar(ref(230)), "230 Café");
		probar("buscar(999)", () -> inv.buscar(ref(999)), null);
		probar("masAlto()", () -> inv.masAlto(), "300 Té");
		probar("anteriorOIgual(200)", () -> inv.anteriorOIgual(ref(200)), "180 Arroz");
		probar("anteriorOIgual(150)", () -> inv.anteriorOIgual(ref(150)), "150 Fideos");
		probar("anteriorOIgual(100)", () -> inv.anteriorOIgual(ref(100)), null);
		probar("anteriorOIgual(1000)", () -> inv.anteriorOIgual(ref(1000)), "300 Té");
		probar("entre(110, 230)", () -> lista(inv.entre(ref(110), ref(230))), "[120 Azúcar, 150 Fideos, 180 Arroz, 230 Café]");
		probar("entre(400, 500)", () -> lista(inv.entre(ref(400), ref(500))), "[]");
		probar("quitar(120)", () -> inv.quitar(ref(120)), "120 Azúcar");
		probar("cantidad()", () -> inv.cantidad(), 5);
		probarError("quitar(120) otra vez", () -> inv.quitar(ref(120)));
		probar("entre(0, 1000)", () -> lista(inv.entre(ref(0), ref(1000))), "[105 Yerba, 150 Fideos, 180 Arroz, 230 Café, 300 Té]");
	}
}
