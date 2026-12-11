package etapa2;

/*
 * Producto para el Inventario (YA ESTÁ HECHO, no hace falta tocarlo).
 * Dos productos se comparan SOLO por el código (igual que los turnos del parcial 2 por horario).
 * Para buscar podés crear una "referencia": new Producto(230, "")
 */
public class Producto implements Comparable<Producto> {
	private int codigo;
	private String nombre;

	public Producto(int codigo, String nombre) {
		this.codigo = codigo;
		this.nombre = nombre;
	}

	public int getCodigo() { return codigo; }
	public String getNombre() { return nombre; }

	public int compareTo(Producto otro) {
		return Integer.compare(codigo, otro.codigo);
	}

	public String toString() {
		return codigo + " " + nombre;
	}
}
