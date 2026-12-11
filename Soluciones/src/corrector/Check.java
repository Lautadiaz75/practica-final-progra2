package corrector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Supplier;

import List.LinkedList;

/*
 * Mini-corrector. NO hace falta que lo entiendas ni que lo toques.
 * (Usa java.util, pero es solo para corregir: en TUS soluciones no se permite).
 *
 *   [OK]     tu resultado coincide con el esperado
 *   [MAL]    dio otra cosa (o tiró una excepción que no correspondía)
 *   [FALTA]  el método todavía tiene el throw "PENDIENTE"
 */
public class Check {
	private static int ok, mal, falta;

	public static void titulo(String t) {
		System.out.println();
		System.out.println("=== " + t + " ===");
	}

	public static void probar(String desc, Supplier<Object> s, Object esperado) {
		try {
			Object r = s.get();
			String dio = String.valueOf(r);
			String esp = String.valueOf(esperado);
			if (dio.equals(esp)) {
				ok++;
				System.out.println("  [OK]    " + desc + " = " + dio);
			} else {
				mal++;
				System.out.println("  [MAL]   " + desc + " -> esperaba " + esp + " pero dio " + dio);
			}
		} catch (RuntimeException e) {
			if (esPendiente(e)) {
				falta++;
				System.out.println("  [FALTA] " + desc);
			} else {
				mal++;
				System.out.println("  [MAL]   " + desc + " -> tiró " + e.getClass().getSimpleName() + ": " + e.getMessage());
			}
		}
	}

	/** Espera que r tire una excepción (que no sea la de PENDIENTE). */
	public static void probarError(String desc, Runnable r) {
		try {
			r.run();
			mal++;
			System.out.println("  [MAL]   " + desc + " -> esperaba una excepción y no tiró nada");
		} catch (RuntimeException e) {
			if (esPendiente(e)) {
				falta++;
				System.out.println("  [FALTA] " + desc);
			} else {
				ok++;
				System.out.println("  [OK]    " + desc + " -> tiró " + e.getClass().getSimpleName()
						+ (e.getMessage() != null ? ": " + e.getMessage() : ""));
			}
		}
	}

	private static boolean esPendiente(Throwable e) {
		while (e != null) {
			if ("PENDIENTE".equals(e.getMessage()))
				return true;
			e = e.getCause();
		}
		return false;
	}

	/** Lista de la cátedra -> "[a, b, c]" respetando el orden. */
	public static <E> String lista(LinkedList<E> l) {
		if (l == null)
			return "null";
		StringBuilder sb = new StringBuilder("[");
		l.First();
		boolean primero = true;
		while (!l.atEnd()) {
			if (!primero)
				sb.append(", ");
			sb.append(l.getCurrent());
			primero = false;
			l.advance();
		}
		return sb.append("]").toString();
	}

	/** Lista de la cátedra -> "[a, b, c]" ORDENADO (para cuando el orden no importa). */
	public static <E> String conjunto(LinkedList<E> l) {
		if (l == null)
			return "null";
		ArrayList<String> xs = new ArrayList<>();
		l.First();
		while (!l.atEnd()) {
			xs.add(String.valueOf(l.getCurrent()));
			l.advance();
		}
		Collections.sort(xs);
		return xs.toString();
	}

	public static void resumen() {
		System.out.println();
		System.out.println("----------------------------------------------");
		System.out.println("  OK: " + ok + "   MAL: " + mal + "   FALTAN: " + falta);
		if (mal == 0 && falta == 0)
			System.out.println("  ¡Todo bien! Pasá al siguiente.");
		System.out.println("----------------------------------------------");
	}
}
