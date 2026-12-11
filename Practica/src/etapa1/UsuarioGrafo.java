package etapa1;

import List.LinkedList;
import List.MyException;
import grafo.GrafoTDA;

/*
 * ETAPA 1 - Ejercicio 4 (guiado): grafos como USUARIO (es el Ej. 2 del parcial 2).
 *
 * Como USUARIO solo podés usar la interfaz GrafoTDA:
 *   vertices(), existeArista(v1, v2), pesoArista(v1, v2), agregarVertice, agregarArista, ...
 * NO podés usar origen, NodoVertice, mAdy, etc.
 *
 * Red de prueba (cada línea = amistad = DOS aristas, una en cada sentido):
 *
 *            Beto
 *          /      \
 *      Ana          Dani ---- Gabi
 *       |  \       /
 *       |   Caro--
 *       |  /
 *       Eva ---- Fede            Hugo (sin amigos)
 *
 *  Ana-Beto, Ana-Caro, Ana-Eva, Beto-Dani, Caro-Dani, Caro-Eva, Dani-Gabi, Eva-Fede
 *
 * Corré etapa1.CorregirEtapa1 para ver cómo vas.
 */
public class UsuarioGrafo {

	/*
	 * 4a) existeVertice(g, v): true si v es un vértice de g.
	 * PASOS:
	 *   1) E[] vs = g.vertices();
	 *   2) recorrer con bandera:  int i = 0; boolean esta = false;
	 *      while (i < vs.length && vs[i] != null && !esta) { if (vs[i].equals(v)) esta = true; i++; }
	 *      (el "vs[i] != null" es por GrafoEst, que devuelve un arreglo de 100 con null al final)
	 *   3) return esta;
	 */
	public static <E> boolean existeVertice(GrafoTDA<E> g, E v) {
		E[] vs = g.vertices();
		int i = 0;
		boolean esta = false;
		while (i < vs.length && vs[i] != null && !esta) {
			if (vs[i].equals(v)) { esta = true; }
			i++;
		}
		return esta;
	}

	/*
	 * 4b) adyacentes(g, v): lista NUEVA con los w tales que existe la arista v -> w.
	 *     MyException si v no existe (¡validá ANTES! GrafoDin tira NullPointerException si no).
	 * PASOS:
	 *   1) si !existeVertice(g, v) -> throw new MyException(...)
	 *   2) recorrer vertices(); para cada w: si g.existeArista(v, w) -> salida.addLast(w)
	 */
	public static <E> LinkedList<E> adyacentes(GrafoTDA<E> g, E v) {
		if (!existeVertice(g, v)) {throw new MyException("El vertice no existe");}
		LinkedList<E> salida = new LinkedList<E>();
		E[] vs = g.vertices();
		int i = 0;
		while (i < vs.length && vs[i] != null) {
			if (g.existeArista(v, vs[i])){
				salida.addLast(vs[i]);
			}
			i++;
		}
		return salida;

		
	}

	/*
	 * 4c) gradoEntrada(g, v): cantidad de aristas que LLEGAN a v (u -> v). MyException si v no existe.
	 * PASOS: igual que el anterior pero contando cuando g.existeArista(u, v)  (¡ojo el orden!)
	 */
	public static <E> int gradoEntrada(GrafoTDA<E> g, E v) {
		if (!existeVertice(g, v)) {throw new MyException("El vertice no existe");}
		int cantidad = 0;
		E[] vs = g.vertices();
		int i = 0;
		while (i < vs.length && vs[i] != null) {
			if (g.existeArista(vs[i], v)){
				cantidad++;
			}
			i++;
		}
		return cantidad;
	}

	/*
	 * 4d) amigosEnComun(g, v, w): los u que son amigos de v Y de w.
	 *     MyException si v o w no existen.  amigosEnComun(Ana, Dani) = [Beto, Caro]
	 * PASOS:
	 *   1) validar v y w
	 *   2) para cada u de vertices(): si existeArista(v, u) && existeArista(w, u) -> agregar u
	 *   (no hace falta chequear repetidos: cada vértice aparece una sola vez en vertices())
	 */
	public static <E> LinkedList<E> amigosEnComun(GrafoTDA<E> g, E v, E w) {
		if (!existeVertice(g, v) && !existeVertice(g, w)) { throw new MyException("Uno de los vertices no existe"); }
		LinkedList<E> salida = new LinkedList<E>();
		E[] vs = g.vertices();
		int i = 0;
		while (i < vs.length && vs[i] != null) {
			E u = vs[i];
			if(g.existeArista(v, u) && g.existeArista(w, u)){
				salida.addLast(u);
			}
			i++;
		}
		return salida;
	}

	/*
	 * 4e) sugerencias(g, v): los w != v que NO son amigos de v y tienen al menos un amigo en común con v.
	 *     sugerencias(Ana) = [Dani, Fede]
	 * IDEA DE DISEÑO (la cátedra pide no duplicar lógica): REUSÁ amigosEnComun.
	 * PASOS:
	 *   1) validar v
	 *   2) para cada w de vertices():
	 *        si w != v (equals)  &&  !existeArista(v, w)  &&  amigosEnComun(g, v, w).getSize() > 0
	 *          -> agregar w
	 *   Como recorrés vertices() una vez, no hay repetidos.
	 *   (Otra forma: recorrer amigos de amigos y evitar repetidos con un "contiene"... más código)
	 */
	public static <E> LinkedList<E> sugerencias(GrafoTDA<E> g, E v) {
		if (!existeVertice(g, v)) { throw new MyException("El vertice no existe"); }
		LinkedList<E> salida = new LinkedList<E>();
		E[] vs = g.vertices();
		int i = 0;
		while (i < vs.length && vs[i] != null) {
			E w = vs[i];
			if(!w.equals(v) && !g.existeArista(v, w) && amigosEnComun(g, v, w).getSize() > 0){
				salida.addLast(w);
			}
			i++;
		}
		return salida;
	}
}
