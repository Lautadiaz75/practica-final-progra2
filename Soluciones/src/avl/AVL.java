package avl;

import java.util.Comparator;

public class AVL<E extends Comparable<E>> implements AVLTDA<E> {
	protected NodoAVL<E> raiz;
	protected int size;
	Comparator<E> comp;

	// CONSTRUCTOR
	public AVL(Comparator<E> comp) {
		raiz = new NodoAVL<E>(null, null); // nodo dummy, altura 0
		size = 0;
		this.comp = comp;
	}

	public int size() {
		return size;
	}

	// ===================== PERTENECE (igual a ABB) =====================
	public boolean pertenece(E elemento) {
		return buscar(elemento).getElemento() != null;
	}

	private NodoAVL<E> buscar(E elemento) {
		return buscarAux(elemento, raiz);
	}

	private NodoAVL<E> buscarAux(E elemento, NodoAVL<E> nodov) {
		if (nodov.getElemento() == null)
			return nodov;
		else {
			int c = comp.compare(elemento, nodov.getElemento());
			if (c == 0)
				return nodov;
			else if (c < 0)
				return buscarAux(elemento, nodov.getIzq());
			else
				return buscarAux(elemento, nodov.getDer());
		}
	}

	// ===================== AUXILIARES =====================
	private int max(int i, int j) {
		return i > j ? i : j;
	}

	private void actualizarAltura(NodoAVL<E> t) {
		t.setAltura(max(t.getIzq().getAltura(), t.getDer().getAltura()) + 1);
	}

	// BF(X) = Altura(SubArbolDerecho(X)) - Altura(SubArbolIzquierdo(X))
	private int factorBalanceo(NodoAVL<E> t) {
		return t.getDer().getAltura() - t.getIzq().getAltura();
	}

	/*
	 * Pone a "nuevo" en el lugar que ocupaba "viejo" dentro del árbol:
	 * - si "viejo" era la raíz, "nuevo" pasa a ser la raíz;
	 * - si no, "nuevo" pasa a ser el hijo (izq o der, el que corresponda) del padre de "viejo".
	 * Esto es lo que le faltaba a la rotación original: asumía que el nodo
	 * desbalanceado era siempre hijo derecho de su padre (el caso 5-8 de la diapositiva).
	 */
	private void reemplazarEnPadre(NodoAVL<E> viejo, NodoAVL<E> nuevo) {
		NodoAVL<E> padre = viejo.getPadre();
		nuevo.setPadre(padre);
		if (padre == null)
			raiz = nuevo;
		else if (padre.getIzq() == viejo)
			padre.setIzq(nuevo);
		else
			padre.setDer(nuevo);
	}

	// ===================== INSERTAR =====================
	public void insertar(E x) {
		insertaux(raiz, x);
	}

	private void insertaux(NodoAVL<E> t, E item) {
		if (t.getElemento() == null) {
			// Llegué a un dummy: lo convierto en hoja y le cuelgo dos dummies (altura 0)
			t.setElemento(item);
			t.setAltura(1);
			t.setIzq(new NodoAVL<E>(null, t));
			t.setDer(new NodoAVL<E>(null, t));
			size++;
		} else {
			int comparacion = comp.compare(item, t.getElemento());
			if (comparacion == 0)
				t.setElemento(item); // el elemento ya estaba: lo reemplazo (no hay repetidos)
			else if (comparacion < 0) {
				insertaux(t.getIzq(), item);
				// Solucionada la inserción, mantengo la propiedad de altura AVL
				if (factorBalanceo(t) < -1) {
					// Pesado a la izquierda. y = elemento de mi hijo izquierdo
					// si item < y => izq-izq => rotación (1)
					// si item > y => izq-der => rotación (2)
					E y = t.getIzq().getElemento();
					if (comp.compare(item, y) < 0)
						rotacion_I(t);
					else
						rotacion_II(t);
				}
			} else {
				insertaux(t.getDer(), item);
				if (factorBalanceo(t) > 1) {
					// Pesado a la derecha. y = elemento de mi hijo derecho
					// si item > y => der-der => rotación (3)
					// si item < y => der-izq => rotación (4)
					E y = t.getDer().getElemento();
					if (comp.compare(item, y) > 0)
						rotacion_III(t);
					else
						rotacion_IV(t);
				}
			}
			// Actualizo la altura del nodo (si hubo rotación, t bajó un nivel
			// y su altura ya quedó bien; recalcularla no cambia nada)
			actualizarAltura(t);
		}
	}

	// ===================== ROTACIONES =====================

	/*
	 * (1) izquierda-izquierda: rotación simple de izquierda a derecha ("sentido horario").
	 *
	 *        x                 y
	 *       / \               / \
	 *      y   C     =>      A   x
	 *     / \                   / \
	 *    A   B                 B   C
	 *
	 * Ejemplo de la diapositiva: x = 8, y = 7, A = 6, B = dummy, C = dummy.
	 */
	private void rotacion_I(NodoAVL<E> x) {
		NodoAVL<E> y = x.getIzq();
		NodoAVL<E> b = y.getDer();

		reemplazarEnPadre(x, y); // y ocupa el lugar de x (también si x era la raíz)

		x.setIzq(b);             // B pasa a ser hijo izquierdo de x (¡no se pierde!)
		b.setPadre(x);

		y.setDer(x);             // x pasa a ser hijo derecho de y
		x.setPadre(y);

		actualizarAltura(x);     // primero x, que quedó abajo
		actualizarAltura(y);     // después y
	}

	/*
	 * (2) izquierda-derecha: rotación doble de izquierda a derecha.
	 * Primero una (3) sobre el hijo izquierdo y después una (1) sobre x.
	 */
	private void rotacion_II(NodoAVL<E> x) {
		rotacion_III(x.getIzq());
		rotacion_I(x);
	}

	/*
	 * (3) derecha-derecha: rotación simple de derecha a izquierda ("sentido antihorario").
	 *
	 *      x                     y
	 *     / \                   / \
	 *    A   y       =>        x   C
	 *       / \               / \
	 *      B   C             A   B
	 */
	private void rotacion_III(NodoAVL<E> x) {
		NodoAVL<E> y = x.getDer();
		NodoAVL<E> b = y.getIzq();

		reemplazarEnPadre(x, y);

		x.setDer(b);
		b.setPadre(x);

		y.setIzq(x);
		x.setPadre(y);

		actualizarAltura(x);
		actualizarAltura(y);
	}

	/*
	 * (4) derecha-izquierda: rotación doble de derecha a izquierda.
	 * Primero una (1) sobre el hijo derecho y después una (3) sobre x.
	 */
	private void rotacion_IV(NodoAVL<E> x) {
		rotacion_I(x.getDer());
		rotacion_III(x);
	}

	// ===================== ELIMINAR =====================
	/*
	 * Igual que en ABB, más el rebalanceo al volver de la recursión.
	 * Devuelve el elemento eliminado, o null si no estaba.
	 */
	public E eliminar(E elemento) {
		E eliminado = eliminarAux(raiz, elemento);
		if (eliminado != null)
			size--;
		return eliminado;
	}

	private E eliminarAux(NodoAVL<E> t, E item) {
		if (t.getElemento() == null)
			return null; // llegué a un dummy: no estaba

		E resultado;
		int comparacion = comp.compare(item, t.getElemento());

		if (comparacion < 0)
			resultado = eliminarAux(t.getIzq(), item);
		else if (comparacion > 0)
			resultado = eliminarAux(t.getDer(), item);
		else {
			resultado = t.getElemento();
			if (t.getIzq().getElemento() == null) {
				// Caso hoja o solo hijo derecho: lo reemplaza su hijo derecho
				reemplazarEnPadre(t, t.getDer());
				return resultado; // t ya no está en el árbol; el padre rebalancea
			} else if (t.getDer().getElemento() == null) {
				// Caso solo hijo izquierdo: lo reemplaza su hijo izquierdo
				reemplazarEnPadre(t, t.getIzq());
				return resultado;
			} else {
				// Caso dos hijos: copio el sucesor (mínimo del subárbol derecho)
				// y lo elimino recursivamente del subárbol derecho, así se
				// rebalancea todo el camino hasta él.
				E sucesor = minimo(t.getDer());
				t.setElemento(sucesor);
				eliminarAux(t.getDer(), sucesor);
			}
		}

		if (resultado != null)
			rebalancear(t);
		return resultado;
	}

	private E minimo(NodoAVL<E> t) {
		while (t.getIzq().getElemento() != null)
			t = t.getIzq();
		return t.getElemento();
	}

	/*
	 * Al eliminar no tenemos "el último elemento insertado" para decidir la rotación,
	 * así que miramos las alturas de los nietos:
	 * - pesado a la izquierda: si el hijo izq no está pesado a la derecha => (1), si no => (2)
	 * - pesado a la derecha:  si el hijo der no está pesado a la izquierda => (3), si no => (4)
	 */
	private void rebalancear(NodoAVL<E> t) {
		int bf = factorBalanceo(t);
		if (bf < -1) {
			if (factorBalanceo(t.getIzq()) <= 0)
				rotacion_I(t);
			else
				rotacion_II(t);
		} else if (bf > 1) {
			if (factorBalanceo(t.getDer()) >= 0)
				rotacion_III(t);
			else
				rotacion_IV(t);
		} else
			actualizarAltura(t);
	}

	// ===================== TO STRING =====================
	// Recorrido inorden: muestra los elementos ordenados con su altura entre paréntesis
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder("[");
		inorden(raiz, sb);
		if (sb.length() > 1)
			sb.setLength(sb.length() - 2);
		return sb.append("]").toString();
	}

	private void inorden(NodoAVL<E> t, StringBuilder sb) {
		if (t.getElemento() != null) {
			inorden(t.getIzq(), sb);
			sb.append(t.getElemento()).append("(h=").append(t.getAltura()).append("), ");
			inorden(t.getDer(), sb);
		}
	}

	// =====================================================================
	// ====================  MIS EJERCICIOS  ===============================
	// =====================================================================
	// Este AVL (2026) usa DUMMIES igual que el ABB: hijo vacío = getElemento() == null.
	// OJO: insertar(x) con un x repetido NO avisa: REEMPLAZA el elemento y no cambia size.
	// OJO 2: el paquete avl NO trae DefaultComparator: usá new abb.DefaultComparator<T>().

	// ---------- ETAPA 2 - Ejercicio 10 (los usa Inventario) ----------

	/**
	 * obtener(x): devuelve el elemento GUARDADO en el árbol que es igual a x
	 * (según comp), o null si no está.
	 * Sirve cuando x es solo una "referencia" (ej: un Producto con el código y nombre vacío).
	 * Pista: ya existe buscar(x) (privado), que devuelve el nodo o un dummy.
	 */
	public E obtener(E x) {
		return buscar(x).getElemento();
	}

	/** maximo(): el mayor elemento, o null si está vacío. Pista: siempre a la derecha. */
	public E maximo() {
		NodoAVL<E> n = raiz;
		E res = null;
		while (n.getElemento() != null) {
			res = n.getElemento();
			n = n.getDer();
		}
		return res;
	}

	/**
	 * piso(x): el MAYOR elemento que es <= x, o null si no hay. O(log n).
	 * Pista: bajá como en una búsqueda; cada vez que vas a la DERECHA el nodo actual
	 *        es candidato (es <= x). Si encontrás x exacto, es ese.
	 */
	public E piso(E x) {
		NodoAVL<E> n = raiz;
		E candidato = null;
		boolean exacto = false;
		while (n.getElemento() != null && !exacto) {
			int c = comp.compare(n.getElemento(), x);
			if (c == 0) {
				candidato = n.getElemento();
				exacto = true;
			} else if (c < 0) {
				candidato = n.getElemento();
				n = n.getDer();
			} else
				n = n.getIzq();
		}
		return candidato;
	}

	/**
	 * rango(a, b): LinkedList NUEVA con los elementos en [a, b], de menor a mayor.
	 * Pista: in-orden con PODA: bajás a la izquierda solo si nodo > a,
	 *        lo agregás si a <= nodo <= b, bajás a la derecha solo si nodo < b.
	 */
	public List.LinkedList<E> rango(E a, E b) {
		List.LinkedList<E> salida = new List.LinkedList<E>();
		rangoAux(raiz, a, b, salida);
		return salida;
	}
	private void rangoAux(NodoAVL<E> n, E a, E b, List.LinkedList<E> salida) {
		if (n.getElemento() != null) {
			int ca = comp.compare(n.getElemento(), a);
			int cb = comp.compare(n.getElemento(), b);
			if (ca > 0)
				rangoAux(n.getIzq(), a, b, salida);
			if (ca >= 0 && cb <= 0)
				salida.addLast(n.getElemento());
			if (cb < 0)
				rangoAux(n.getDer(), a, b, salida);
		}
	}

	// ---------- SIMULACRO 2 - Ejercicio 2 (lo usa ConjuntoAVL) ----------

	// inorden(): LinkedList NUEVA con todos los elementos ordenados. O(n) (más los addLast).
	public List.LinkedList<E> inorden() {
		List.LinkedList<E> salida = new List.LinkedList<E>();
		inordenAux(raiz, salida);
		return salida;
	}
	private void inordenAux(NodoAVL<E> n, List.LinkedList<E> salida) {
		if (n.getElemento() != null) {
			inordenAux(n.getIzq(), salida);
			salida.addLast(n.getElemento());
			inordenAux(n.getDer(), salida);
		}
	}
}
