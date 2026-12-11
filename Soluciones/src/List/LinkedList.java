package List;

public class LinkedList<E> implements List<E> {
	private Node<E> head;
	private int size;
	private Node<E> current;
	//constructor
	public LinkedList(){
		head=null; 
		size=0;
	}
	public void addFirst(E newElement){
		Node<E> n=new Node<E>(newElement);
		n.setNext(head);
		head=n;
		size++;
	}
	
	public void addLast(E newElement){
		Node<E> n=new Node<E>(newElement);
		if(head==null)
			head=n;
		else{
			Node<E> i=head;
			while(i.getNext()!=null)
				i=i.getNext();
			i.setNext(n);
		}
		size++;
	}

	public void removeFirst()throws MyException{
		if(head==null)
			throw new MyException("La lista está vacia, no se puede eliminar primero");
		Node<E> aux=head.getNext();
		head.setNext(null);
		head=aux;
		size--;
	}
	
	public void removeLast()throws MyException{
		if(head==null)
			throw new MyException("La lista está vacia, no se puede eliminar ultimo");
		if(size==1)
			head=null;
		else{
			Node<E> aux=head;
			Node<E> aux2=aux.getNext();
			while(aux2.getNext()!=null){aux=aux2;aux2=aux2.getNext();}
			aux.setNext(null);
		}
		size--;
	}
	
	public void remove(E element)throws MyException{
		if(head==null)
			throw new MyException("La lista está vacia, no se puede eliminar");
		if(element.equals(head.getElement()))
			removeFirst();
		Node<E> aux=head;
		while(aux!=null && !aux.getNext().getElement().equals(element)) 
			aux=aux.getNext();
		if(aux==null)
			throw new MyException("El elemento no pertenece a la lista, no se puede eliminar");
		Node<E> aEliminar = aux.getNext();
		aux.setNext(aEliminar.getNext());
		aEliminar.setNext(null);
		size--;
	}
	
	public void removeAll(E element)throws MyException{
		if(head==null)
			throw new MyException("La lista está vacia, no se puede eliminar");
		Node<E> aux=head;
		while(aux!=null) 
		{
			if(aux.getElement().equals(element))
				remove(element);
			aux=aux.getNext();
		}
		
	}
	
	public void First(){current=head;}
	
	public void advance()throws MyException{
		if(current==null)
			throw new MyException("Fuera de lista");
		else
			current=current.getNext();
	}
	
	public E getCurrent()throws MyException{
		if(current==null)
			throw new MyException("No se puede devolver el nodo actual porque es nulo");
		return current.getElement();
	}
	
	public boolean atEnd(){return current==null;}
	
	public int getSize() {
		return size;
	}
	
	public E elementAt(int pos) {
		if(pos>size) {
			throw new MyException("El índice está fuera del rango de la lista");
		}
		Node<E> aux=head;
		int contador=0;
		while(contador<pos) {
			aux=aux.getNext();
			contador++;
		}
		return aux.getElement();
	}
	
	public void removeAt(int pos) {
		if(pos>size) {
			throw new MyException("El índice está fuera del rango de la lista");
		}
		if(size==1)
			head=null;
		Node<E> aux=head;
		int contador=0;
		while(contador<pos-1) {
			aux=aux.getNext();
			contador++;
		}
		Node<E> aEliminar = aux.getNext();
		aux.setNext(aEliminar.getNext());
		aEliminar.setNext(null);
		size--;
	}
	
	public String toString() {
		String salida = "[";
		Node<E> aux=head;
		while(aux!=null) {
			salida+=" "+aux.getElement().toString()+" ->";
			aux=aux.getNext();
		}
		salida=salida.substring(0, salida.length()-2);
		return salida+"]";
	}
	

	// =====================================================================
	// ====================  MIS EJERCICIOS  ===============================
	// =====================================================================
	// Acá sos IMPLEMENTADOR: podés usar head, size y los nodos directamente.

	// ---------- ETAPA 1 - Ejercicio 2 (guiado) ----------

	/*
	 * 2a) contiene(x): true si x está en la lista.
	 * PASOS:
	 *   1) Node<E> aux = head;  boolean encontrado = false;
	 *   2) while (aux != null && !encontrado):
	 *        si aux.getElement().equals(x) -> encontrado = true
	 *        si no -> aux = aux.getNext()
	 *   3) return encontrado;
	 * OJO: nada de "return" adentro del while ni break: la cátedra usa bandera.
	 */
	public boolean contiene(E x) {
		Node<E> aux = head;
		boolean encontrado = false;
		while (aux != null && !encontrado) {
			if (aux.getElement().equals(x))
				encontrado = true;
			else
				aux = aux.getNext();
		}
		return encontrado;
	}

	/*
	 * 2b) eliminar(x): versión CORREGIDA del remove(x) de la cátedra
	 *     (el original rompe si x es el primero o si x no está: probalo).
	 *     Saca la PRIMERA aparición de x. MyException si la lista está vacía o x no está.
	 * PASOS:
	 *   1) si head == null -> throw new MyException("...")
	 *   2) si head.getElement().equals(x) -> removeFirst() y listo (¡no sigas!)
	 *   3) si no: recorré con "anterior" mirando anterior.getNext():
	 *        Node<E> ant = head;
	 *        while (ant.getNext() != null && !ant.getNext().getElement().equals(x)) ant = ant.getNext();
	 *   4) si ant.getNext() == null -> no estaba -> throw
	 *   5) si no: ant.setNext(ant.getNext().getNext());  size--;
	 *   Dibujá los nodos en papel antes de escribir el código.
	 */
	public void eliminar(E x) {
		if (head == null)
			throw new MyException("Lista vacía: no se puede eliminar");
		if (head.getElement().equals(x))
			removeFirst();
		else {
			Node<E> ant = head;
			while (ant.getNext() != null && !ant.getNext().getElement().equals(x))
				ant = ant.getNext();
			if (ant.getNext() == null)
				throw new MyException("El elemento no pertenece a la lista");
			Node<E> aEliminar = ant.getNext();
			ant.setNext(aEliminar.getNext());
			aEliminar.setNext(null);
			size--;
		}
	}

	/*
	 * 2c) invertir(): da vuelta la lista RE-ENLAZANDO los nodos (sin crear nodos nuevos
	 *     y sin estructuras auxiliares). [1,2,3] -> [3,2,1]
	 * PASOS (tres punteros: anterior, actual, siguiente):
	 *   1) Node<E> ant = null;  Node<E> act = head;
	 *   2) while (act != null):
	 *        Node<E> sig = act.getNext();   // guardo el resto antes de perderlo
	 *        act.setNext(ant);              // doy vuelta la flecha
	 *        ant = act;  act = sig;         // avanzo los dos
	 *   3) head = ant;   (el último nodo pasa a ser la cabeza)
	 *   Orden: O(n), una sola pasada.
	 */
	public void invertir() {
		Node<E> ant = null;
		Node<E> act = head;
		while (act != null) {
			Node<E> sig = act.getNext();
			act.setNext(ant);
			ant = act;
			act = sig;
		}
		head = ant;
	}

	// ---------- SIMULACRO 1 - Ejercicio 1 ----------

	// O(n^2): para cada nodo recorro el resto de la lista. Sin estructuras auxiliares.
	public void eliminarRepetidos() {
		Node<E> act = head;
		while (act != null) {
			Node<E> ant = act;
			while (ant.getNext() != null) {
				if (ant.getNext().getElement().equals(act.getElement())) {
					Node<E> aEliminar = ant.getNext();
					ant.setNext(aEliminar.getNext());
					aEliminar.setNext(null);
					size--;
				} else
					ant = ant.getNext();
			}
			act = act.getNext();
		}
	}

	// Devuelve una lista NUEVA (no expone nodos internos).
	// Orden: O(hasta + k^2) con k = hasta-desde+1, porque el addLast de la cátedra
	// recorre toda la lista cada vez. Con addFirst + invertir() quedaría O(hasta + k).
	public LinkedList<E> sublista(int desde, int hasta) {
		if (desde < 0 || hasta >= size || desde > hasta)
			throw new MyException("Rango inválido");
		LinkedList<E> salida = new LinkedList<E>();
		Node<E> aux = head;
		int i = 0;
		while (i <= hasta) {
			if (i >= desde)
				salida.addLast(aux.getElement());
			aux = aux.getNext();
			i++;
		}
		return salida;
	}

	// O(n): apilo todo y comparo la lista contra la pila (que la devuelve al revés).
	public boolean esCapicua() {
		Stack.LinkedStack<E> pila = new Stack.LinkedStack<E>();
		Node<E> aux = head;
		while (aux != null) {
			pila.push(aux.getElement());
			aux = aux.getNext();
		}
		aux = head;
		boolean capicua = true;
		while (aux != null && capicua) {
			if (!aux.getElement().equals(pila.pop()))
				capicua = false;
			aux = aux.getNext();
		}
		return capicua;
	}
}
