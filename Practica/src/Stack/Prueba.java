package Stack;

public class Prueba {

	public static void main(String[] args) {
		Stack<Integer> miPila = new ArrayStack<Integer>();
		miPila.push(3);
		miPila.push(2);
		miPila.push(1);
		miPila.push(3);
		miPila.push(2);
		miPila.push(1);
		miPila.push(3);
		miPila.push(2);
		miPila.push(1);
		miPila.push(3);
		miPila.push(2);
		miPila.push(1);
		System.out.println("Lo que hay en el tope es: "+miPila.pop());
	}

}
