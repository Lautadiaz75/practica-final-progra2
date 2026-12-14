package abb;

import java.util.Comparator;
import List.LinkedList;
import queue.LinkedQueue;
import queue.MyException;
public class arbolBB<E extends Comparable<E>> implements ABBTDA<E> {
	protected NodoABB<E> raiz;
	protected int size;
	protected Comparator<E> comp;
	//CONSTRUCTOR
	public arbolBB(Comparator<E> comp) { 
		raiz = new NodoABB<E>(null,null); 
		size = 0;
		this.comp = comp;
	}
	
	//PARA BUSCAR UN ELEMENTO
	public boolean pertenece( E elemento ) { 
		return buscar(elemento).getElemento() != null; 
	}
	private NodoABB<E> buscar( E elemento ) {
		return buscarAux( elemento, raiz );
	}
	private NodoABB<E> buscarAux( E elemento, NodoABB<E> nodov ) {
		 if( nodov.getElemento() == null ) 
			 return nodov;
		 else{
			 int c = comp.compare( elemento, nodov.getElemento() );
			 if( c == 0 ) return nodov;
			 else 
				 if( c < 0 ) 
					 return buscarAux( elemento, nodov.getIzq() );
				 else 
					 return buscarAux( elemento, nodov.getDer() );
		 }
	}
	
	//PARA INSERTAR UN ELEMENTO
	public void insertar( E elemento ) {
		NodoABB<E> nodov = buscar( elemento );
		if( nodov.getElemento() == null ) {
			nodov.setElemento( elemento );
			nodov.setIzq( new NodoABB<E>( null, nodov ) );
			nodov.setDer( new NodoABB<E>( null, nodov ) );
			size++;
		}
		else {
			throw new MyException("Elemento repetido");
		}
	}
	
	//La solución anterior es más simple pero podía ir por la alternativa
	//insertar alternativo recursivo como lo vimos en clase:
	public void insertar2( E elemento ) {
		insertarAux( elemento, raiz ); 
	}
	private void insertarAux( E elemento, NodoABB<E> nodov ) {
		if( nodov.getElemento() == null ) {
			nodov.setElemento( elemento ); size++;
			nodov.setIzq( new NodoABB<E>( null, nodov ) );
			nodov.setDer( new NodoABB<E>( null, nodov ) );
		} 
		else {
			int c = comp.compare( elemento, nodov.getElemento() );
			if( c == 0 ) { throw new MyException("Elemento repetido"); }
			else 
				if( c < 0 ) 
					insertarAux( elemento, nodov.getIzq() );
				else 
					insertarAux( elemento, nodov.getDer() );
		}
	}
	 
	//PARA ELIMINAR UN ELEMENTO
	// retorna null si no pudo eliminar a k, retorna k si la pudo eliminar
	public E eliminar( E elemento ) {
		NodoABB<E> p = buscar( elemento );
		if( p.getElemento() != null ) {
			E eliminado = p.getElemento();
			eliminarAux( p );
			size--;
			return eliminado;
		} 
		else 
			return null;
	}
	private boolean isExternal( NodoABB<E> p ) { 
		return p.getIzq().getElemento() == null && p.getDer().getElemento() == null; 
	}
	private boolean soloTieneHijoIzquierdo( NodoABB<E> p ) {
		return p.getIzq().getElemento() != null &&  p.getDer().getElemento() == null;
	}
	private boolean soloTieneHijoDerecho( NodoABB<E> p ) {
		return p.getDer().getElemento() != null && p.getIzq().getElemento() == null;
	}
	
	private void eliminarAux( NodoABB<E> p ) {
		if( isExternal(p) ) {  // p es hoja: Convertir el nodo en un dummy y soltar sus hijos dummy.
			p.setElemento( null );  
			p.setIzq( null );  
			p.setDer( null );
		}
		else {  // p no es hoja
			if( soloTieneHijoIzquierdo(p) ) {
				// Enganchar al padre de p con el hijo izquierdo de p
				if( p.getPadre().getIzq() == p ) // p es el hijo izquierdo de su padre
					p.getPadre().setIzq( p.getIzq() );  // el hijo izq del padre de p es ahora el hijo de p
				else // p es el hijo derecho de su padre
					p.getPadre().setDer( p.getIzq() ); // el hijo derecho del padre de p es el hijo de p
				p.getIzq().setPadre( p.getPadre() ); // Ahora el padre del hijo izq de p es su abuelo
			} 
			else 
				if( soloTieneHijoDerecho(p) ) {
					// Enganchar al padre de p con el hijo derecho de p
					if( p.getPadre().getIzq() == p ) // p es hijo izquierdo de su padre
						p.getPadre().setIzq( p.getDer() ); // el hijo izq del padre de p es el hijo de p
					else
						p.getPadre().setDer( p.getDer() ); // el hijo derecho del padre de p es el hijo de p
					p.getDer().setPadre( p.getPadre() ); // Ahora el padre del hijo der. de p es su abuelo
				} 
				else { // p tiene dos hijos: seteo como rótulo de p al rótulo del sucesor inorder de p.
					p.setElemento( eliminarMinimo( p.getDer() ) );
				}
		}	
	}
	
	// Elimina el nodo con elemento mínimo del subárbol que tiene como raíz a p
	// El mínimo rótulo del subárbol que tiene como raíz a p es el rótulo del primer nodo que 
	// encuentro yendo a la izquierda que no tiene hijo izquierdo 
	private E eliminarMinimo( NodoABB<E> p ) {
		if( p.getIzq().getElemento() == null ) {  // El hijo izquierdo de p es un dummy
			E aRetornar = p.getElemento();  // salvo el rótulo a devolver
			if( p.getDer().getElemento() == null ) { // p es hoja (pues sus hijos son dummy)
				p.setElemento( null ); // Convierto a p en dummy haciendo nulo su rótulo
				p.setIzq( null ); // y desenganchando sus dos hijos dummy
				p.setDer( null );
			} 
			else { 
				// p solo tiene hijo derecho (xq no tiene izquierdo)
				// Engancho al padre de p con el hijo derecho de p.
				// Seguro tiene que ser el hijo derecho de su padre.
				p.getPadre().setIzq( p.getDer() );
				p.getDer().setPadre( p.getPadre() );
			}
			return aRetornar;
		} 
		else { // Si p tiene hijo izquierdo, entonces p.getRotulo() no es el mínimo.
			// El mínimo tiene que estar en el subárbol izquierdo
			return eliminarMinimo( p.getIzq() );
		}
	
	}

	//un método para mostrar el árbol
	public String toString() {
		return preorder( raiz );
	}
	private String inorder( NodoABB<E> nodov ) {
		if( nodov.getElemento() != null ) {
			return "(" + inorder( nodov.getIzq()) + nodov.getElemento() + inorder( nodov.getDer() ) + ")";
		}	 
		else return "";
	}
	private String preorder( NodoABB<E> nodov ) {
		if( nodov.getElemento() != null ) {
			return "(" + nodov.getElemento() + preorder(nodov.getIzq()) + preorder(nodov.getDer()) + ")";
		}	 
		else return "";
	}
	private String postorder( NodoABB<E> nodov ) {
		if( nodov.getElemento() != null ) {
			return "(" + postorder(nodov.getIzq()) + postorder(nodov.getDer()) + nodov.getElemento() + ")";
		}	 
		else return "";
	}
	

	// =====================================================================
	// ====================  MIS EJERCICIOS  ===============================
	// =====================================================================
	// Acá sos IMPLEMENTADOR: usás raiz y los nodos.
	// RECORDÁ: este ABB usa nodos DUMMY. Un "hijo vacío" NO es null: es un nodo
	// con getElemento() == null. Por eso el caso base casi siempre es:
	//        if (nodo.getElemento() == null) ...
	//
	// Árbol de prueba (el del parcial): insertando 20,16,64,6,18,37,78,17,50,98,60
	//
	//                 20                 nivel 0
	//              /      \
	//           16          64           nivel 1
	//          /  \        /   \
	//         6    18    37     78       nivel 2
	//             /        \      \
	//           17          50     98    nivel 3
	//                         \
	//                          60        nivel 4

	// ---------- ETAPA 1 - Ejercicio 3 (guiado, RECURSIVO) ----------
	// Patrón: un método público que llama a uno privado "Aux" que recibe el nodo.

	/*
	 * 3a) minimo(): el menor elemento. MyException si está vacío.
	 * PASOS:
	 *   1) si raiz.getElemento() == null -> throw new MyException(...)   (usá List.MyException)
	 *   2) return minimoAux(raiz);
	 * minimoAux(n):
	 *   caso base:    si n.getIzq().getElemento() == null -> n es el más chico -> return n.getElemento()
	 *   caso general: return minimoAux(n.getIzq())
	 * Orden: O(h). Balanceado O(log n); degenerado O(n).
	 */
	public E minimo() {
		if (raiz.getElemento() == null ) {throw new MyException("Arbol vacio"); }
		return minimoAux( raiz );
	}
	private E minimoAux(NodoABB<E> n) {
		if( n.getIzq().getElemento() == null ){ return n.getElemento(); }
		return minimoAux(n.getIzq());
	}

	/*
	 * 3b) contarHojas(): cantidad de hojas (0 si está vacío).
	 * contarHojasAux(n):
	 *   caso base 1: n es dummy -> 0
	 *   caso base 2: n es hoja (sus dos hijos son dummy) -> 1      (tip: ya existe isExternal(n))
	 *   caso general: contarHojasAux(izq) + contarHojasAux(der)
	 * Orden: O(n) siempre: visita todos los nodos (balanceado o no).
	 */
	public int contarHojas() {
		return contarHojasAux( raiz );
	}
	private int contarHojasAux(NodoABB<E> n) {
		if ( n.getElemento() == null ) { return  0; }
		if ( n.getIzq().getElemento() == null && n.getDer().getElemento() == null ) { return 1; }
		return contarHojasAux(n.getIzq()) + contarHojasAux(n.getDer());

	}

	/*
	 * 3c) nivel(x): nivel de x (raíz = 0). MyException si x no está.
	 * nivelAux(n, x):
	 *   caso base 1: n dummy -> x no está -> throw
	 *   caso base 2: comp.compare(x, n.getElemento()) == 0 -> 0
	 *   caso general: si x es menor -> 1 + nivelAux(izq, x); si no -> 1 + nivelAux(der, x)
	 *   (el "1 +" es el escalón que bajé)
	 * Orden: O(h). Balanceado O(log n); degenerado O(n).
	 */
	public int nivel(E x) {
		return nivelAux( raiz, x);
	}
	private int nivelAux(NodoABB<E> n, E x) {
		if ( n.getElemento() == null ) { throw new MyException("No se encuentra en el Arbol"); }
		int c = comp.compare(x, n.getElemento());
		if ( c == 0) { return 0; }
		if ( c > 0) { return 1 + nivelAux(n.getDer(), x); }
		else { return 1 + nivelAux(n.getIzq(), x); }
	}

	/*
	 * 3d) altura(): en ARISTAS. Vacío = -1, solo raíz = 0. (el de prueba da 4)
	 * alturaAux(n):
	 *   caso base: n dummy -> -1
	 *   caso general: 1 + max(alturaAux(izq), alturaAux(der))
	 *   (Math.max se puede usar: es java.lang, no java.util)
	 */
	public int altura() {
		if (raiz.getElemento() == null) {return -1;}
		if (raiz.getDer().getElemento() == null && raiz.getIzq().getElemento() == null) {return 0;}
		return alturaAux(raiz);
	}
	private int alturaAux(NodoABB<E> n) {
		if ( n.getElemento() == null ) { return -1; }
		return 1 + Math.max(alturaAux(n.getIzq()), alturaAux(n.getDer()));
	}

	/*
	 * 3e) inordenLista(): LinkedList NUEVA con los elementos de menor a mayor.
	 *     (devolver una lista nueva = "no exponer la estructura interna")
	 * PASOS:
	 *   1) crear LinkedList<E> salida;  2) inordenAux(raiz, salida);  3) return salida;
	 * inordenAux(n, salida):
	 *   si n no es dummy: inordenAux(izq) ; salida.addLast(n.getElemento()) ; inordenAux(der)
	 *   (in-orden = izquierda, YO, derecha)
	 */
	public List.LinkedList<E> inordenLista() {
		LinkedList<E> salida = new LinkedList<E>();
		inordenAux(raiz, salida);
		return salida;
	}
	private void inordenAux(NodoABB<E> n, List.LinkedList<E> salida) {
		if (n.getElemento() != null){ 
			inordenAux(n.getIzq(), salida);
			salida.addLast(n.getElemento());
			inordenAux(n.getDer(), salida);
		}
	}

	// ---------- ETAPA 2 - Ejercicio 8 (pistas cortas) ----------

	/** 8a) maximo(): el mayor. MyException si está vacío. Pista: espejo de minimo. */
	public E maximo() {
		if ( raiz.getElemento() == null ) { throw new MyException("Arbol vacio"); }
		return maximoAux( raiz );
	}
	private E maximoAux( NodoABB<E> n){
		if ( n.getDer().getElemento() == null ) { return n.getElemento(); }
		return maximoAux(n.getDer());
	}

	/**
	 * 8b) contarEnRango(a, b): cuántos elementos hay en [a, b].
	 * Pista: NO bajes a la izquierda si el nodo es < a (ahí todo es más chico),
	 *        NO bajes a la derecha si el nodo es > b.
	 */
	public int contarEnRango(E a, E b) {
		return contarEnRangoAux( raiz, a, b);
	}
	private int contarEnRangoAux(NodoABB<E> n, E a, E b ){
		
		if ( n.getElemento() == null ) { return 0; }
		int compareA = comp.compare(n.getElemento(), a);
		int compareB = comp.compare(n.getElemento(), b);

		if ( compareA < 0) { return contarEnRangoAux( n.getDer(), a, b); }
		if ( compareB > 0) { return contarEnRangoAux( n.getIzq(), a, b); }

		return 1 + contarEnRangoAux(n.getIzq(), a, b) + contarEnRangoAux(n.getDer(), a, b);

	}

	/**
	 * 8c) sucesor(x): el MENOR elemento que es estrictamente MAYOR que x (x puede no estar).
	 *     null si no hay. Sin recorrer todo el árbol: O(h).
	 * Pista: bajá como en una búsqueda. Cada vez que vas a la IZQUIERDA, el nodo
	 *        actual es un candidato (es mayor que x). Te quedás con el último candidato.
	 */
	public E sucesor(E x) {
		E candidato = null;
		NodoABB<E> n = raiz;
		while ( n.getElemento() != null ) {
			if (comp.compare(n.getElemento(), x) > 0){
				candidato = n.getElemento();
				n = n.getIzq();
			}
			else {
				n = n.getDer();
			}
		}
		return candidato;
	}

	/**
	 * 8d) porNiveles(): "20 16 64 6 18 37 78 17 50 98 60" (separados por un espacio, sin espacio al final).
	 * Pista: recorrido en ANCHO con una cola de la cátedra (queue.LinkedQueue) de NODOS.
	 */
	public String porNiveles() {

		if ( raiz.getElemento() == null ) { return ""; }
		StringBuilder sb = new StringBuilder();

		LinkedQueue<NodoABB<E>> porNiveles = new LinkedQueue<>();

		porNiveles.enqueue(raiz);

		while (!porNiveles.isEmpty()) {
			NodoABB<E> actual = porNiveles.dequeue();
			if (sb.length() > 0) { sb.append(" "); }
			sb.append(actual.getElemento());
			if (actual.getIzq().getElemento() != null) { porNiveles.enqueue(actual.getIzq());}
			if (actual.getDer().getElemento() != null) { porNiveles.enqueue(actual.getDer());}
		}
		return sb.toString();
	}

	// ---------- SIMULACRO 2 - Ejercicio 1 ----------

	// contarEnNivel(k): cantidad de nodos en el nivel k (0 = raíz).
	// Orden: O(n) en el peor caso (si k es el último nivel visito casi todo);
	// nunca baja más allá del nivel k. Igual en balanceado y degenerado: O(n).
	public int contarEnNivel(int k) {
		return contarEnNivelAux(raiz, k);
	}
	private int contarEnNivelAux(NodoABB<E> n, int k) {
		if (n.getElemento() == null || k < 0)
			return 0;
		if (k == 0)
			return 1;
		return contarEnNivelAux(n.getIzq(), k - 1) + contarEnNivelAux(n.getDer(), k - 1);
	}

	// camino(x): lista desde la raíz hasta x inclusive. MyException si x no está.
	// Orden: O(h) para bajar + O(h^2) por los addLast de la cátedra (cada uno recorre la lista).
	// Balanceado: O(log^2 n); degenerado: O(n^2). (Con addFirst + recursión a la vuelta sería O(h)).
	public List.LinkedList<E> camino(E x) {
		List.LinkedList<E> salida = new List.LinkedList<E>();
		caminoAux(raiz, x, salida);
		return salida;
	}
	private void caminoAux(NodoABB<E> n, E x, List.LinkedList<E> salida) {
		if (n.getElemento() == null)
			throw new List.MyException("El elemento " + x + " no pertenece al árbol");
		salida.addLast(n.getElemento());
		int c = comp.compare(x, n.getElemento());
		if (c < 0)
			caminoAux(n.getIzq(), x, salida);
		else if (c > 0)
			caminoAux(n.getDer(), x, salida);
	}

	// kEsimo(k): el k-ésimo menor (k = 1 es el mínimo). MyException si k < 1 o k > size.
	// Recorro in-orden contando; corto cuando lo encuentro.
	// Orden: O(n) peor caso (k = size), balanceado o no. (Sin tamaños en los nodos no se puede mejor).
	public E kEsimo(int k) {
		if (k < 1 || k > size)
			throw new List.MyException("k fuera de rango: " + k);
		int[] contador = { 0 };  // arreglo de 1 para poder modificarlo dentro de la recursión
		return kEsimoAux(raiz, k, contador);
	}
	private E kEsimoAux(NodoABB<E> n, int k, int[] contador) {
		if (n.getElemento() == null)
			return null;
		E res = kEsimoAux(n.getIzq(), k, contador);
		if (res == null) {
			contador[0]++;
			if (contador[0] == k)
				res = n.getElemento();
			else
				res = kEsimoAux(n.getDer(), k, contador);
		}
		return res;
	}
}
