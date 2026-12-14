package simulacro2;

import static corrector.Check.*;

import abb.DefaultComparator;
import abb.arbolBB;

/*
 * Corrector del SIMULACRO 2. Copialo a src/simulacro2/ recién cuando hayas terminado.
 */
public class CorregirSimulacro2 {

	public static void main(String[] args) {
		ej1();
		ej2();
		ej3();
		resumen();
	}

	static void ej1() {
		titulo("Ej 1 - ABB: contarEnNivel, camino, kEsimo");
		arbolBB<Integer> t = new arbolBB<Integer>(new DefaultComparator<Integer>());
		for (int x : new int[] { 20, 16, 64, 6, 18, 37, 78, 17, 50, 98, 60 })
			t.insertar(x);
		arbolBB<Integer> vacio = new arbolBB<Integer>(new DefaultComparator<Integer>());
		probar("contarEnNivel(0)", () -> t.contarEnNivel(0), 1);
		probar("contarEnNivel(2)", () -> t.contarEnNivel(2), 4);
		probar("contarEnNivel(3)", () -> t.contarEnNivel(3), 3);
		probar("contarEnNivel(4)", () -> t.contarEnNivel(4), 1);
		probar("contarEnNivel(7)", () -> t.contarEnNivel(7), 0);
		probar("vacío: contarEnNivel(0)", () -> vacio.contarEnNivel(0), 0);
		probar("camino(60)", () -> lista(t.camino(60)), "[20, 64, 37, 50, 60]");
		probar("camino(20)", () -> lista(t.camino(20)), "[20]");
		probar("camino(17)", () -> lista(t.camino(17)), "[20, 16, 18, 17]");
		probarError("camino(99)", () -> t.camino(99));
		probar("kEsimo(1)", () -> t.kEsimo(1), 6);
		probar("kEsimo(5)", () -> t.kEsimo(5), 20);
		probar("kEsimo(11)", () -> t.kEsimo(11), 98);
		probarError("kEsimo(0)", () -> t.kEsimo(0));
		probarError("kEsimo(12)", () -> t.kEsimo(12));
	}

	static void ej2() {
		titulo("Ej 2 - ConjuntoAVL");
		ConjuntoAVL<Integer> a = new ConjuntoAVL<Integer>();
		probar("agregar 5,3,8,1 -> cantidad()", () -> { a.agregar(5); a.agregar(3); a.agregar(8); a.agregar(1); return a.cantidad(); }, 4);
		probar("agregar(3) otra vez", () -> a.agregar(3), false);
		probar("cantidad()", () -> a.cantidad(), 4);
		probar("pertenece(8)", () -> a.pertenece(8), true);
		probar("pertenece(7)", () -> a.pertenece(7), false);
		probar("elementos()", () -> lista(a.elementos()), "[1, 3, 5, 8]");
		probar("sacar(5)", () -> a.sacar(5), true);
		probar("sacar(5) otra vez", () -> a.sacar(5), false);
		probar("elementos()", () -> lista(a.elementos()), "[1, 3, 8]");
		ConjuntoAVL<Integer> b = new ConjuntoAVL<Integer>();
		b.agregar(3); b.agregar(4); b.agregar(8); b.agregar(10);
		probar("{1,3,8} union {3,4,8,10}", () -> lista(a.union(b).elementos()), "[1, 3, 4, 8, 10]");
		probar("{1,3,8} interseccion {3,4,8,10}", () -> lista(a.interseccion(b).elementos()), "[3, 8]");
		probar("  ...los originales no cambiaron", () -> lista(a.elementos()) + " " + lista(b.elementos()), "[1, 3, 8] [3, 4, 8, 10]");
		probar("interseccion con vacío", () -> a.interseccion(new ConjuntoAVL<Integer>()).cantidad(), 0);
	}

	static void ej3() {
		titulo("Ej 3 - MapaSubte");
		MapaSubte<String> m = new MapaSubte<String>();
		for (String e : new String[] { "Retiro", "Centro", "Once", "Congreso", "Lima", "Boedo", "Isla" })
			m.agregarEstacion(e);
		probarError("agregarEstacion(Once) repetida", () -> m.agregarEstacion("Once"));
		probar("cantidadEstaciones()", () -> m.cantidadEstaciones(), 7);
		m.conectar("Retiro", "Centro", 4);
		m.conectar("Centro", "Once", 3);
		m.conectar("Centro", "Lima", 2);
		m.conectar("Lima", "Congreso", 5);
		m.conectar("Once", "Congreso", 1);
		m.conectar("Congreso", "Boedo", 6);
		probarError("conectar(Once, Congreso, 2)  (ya conectadas)", () -> m.conectar("Once", "Congreso", 2));
		probarError("conectar(Congreso, Once, 2)  (ya conectadas, al revés)", () -> m.conectar("Congreso", "Once", 2));
		probarError("conectar(Once, Marte, 2)  (no existe)", () -> m.conectar("Once", "Marte", 2));
		probarError("conectar(Once, Once, 2)", () -> m.conectar("Once", "Once", 2));
		probarError("conectar(Isla, Boedo, 0)  (minutos inválidos)", () -> m.conectar("Isla", "Boedo", 0));
		probar("tiempoDirecto(Once, Congreso)", () -> m.tiempoDirecto("Once", "Congreso"), 1);
		probar("tiempoDirecto(Congreso, Once)", () -> m.tiempoDirecto("Congreso", "Once"), 1);
		probarError("tiempoDirecto(Retiro, Boedo)  (no directas)", () -> m.tiempoDirecto("Retiro", "Boedo"));
		probar("masCercana(Centro)", () -> m.masCercana("Centro"), "Lima");
		probar("masCercana(Congreso)", () -> m.masCercana("Congreso"), "Once");
		probar("masCercana(Isla)", () -> m.masCercana("Isla"), null);
		probarError("masCercana(Marte)", () -> m.masCercana("Marte"));
		probar("alcanzablesEnParadas(Retiro, 1)", () -> conjunto(m.alcanzablesEnParadas("Retiro", 1)), "[Centro]");
		probar("alcanzablesEnParadas(Retiro, 2)", () -> conjunto(m.alcanzablesEnParadas("Retiro", 2)), "[Centro, Lima, Once]");
		probar("alcanzablesEnParadas(Retiro, 3)", () -> conjunto(m.alcanzablesEnParadas("Retiro", 3)), "[Centro, Congreso, Lima, Once]");
		probar("alcanzablesEnParadas(Retiro, 10)", () -> conjunto(m.alcanzablesEnParadas("Retiro", 10)), "[Boedo, Centro, Congreso, Lima, Once]");
		probar("alcanzablesEnParadas(Isla, 3)", () -> conjunto(m.alcanzablesEnParadas("Isla", 3)), "[]");
		probar("alcanzablesEnParadas(Retiro, 0)", () -> conjunto(m.alcanzablesEnParadas("Retiro", 0)), "[]");
	}
}
