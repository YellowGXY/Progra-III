import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String opcion;
		do {
			System.out.print("Ingrese una palabra, frase o numero: ");
			String s = sc.nextLine();
			Stack<Character> p = new Stack<>();
			Queue<Character> q = new LinkedList<>();
			boolean num = true, sim = true;
			int n = 0;

			for (int i = 0; i < s.length(); i++) {
				char c = Character.toLowerCase(s.charAt(i));
				if (c == ' ') {
					continue;
				}
				p.push(c);
				q.offer(c);
				n++;
				if (c < '0' || c > '9') {
					num = false;
				}
			}

			if (n == 0) {
				sim = false;
			}
			while (sim && !p.isEmpty()) {
				if (!p.pop().equals(q.poll())) {
					sim = false;
				}
			}

			if (sim) {
				System.out.println(num ? "Es capicúa" : "Es palíndromo");
			} else {
				System.out.println("No es palíndromo ni capicúa");
			}
			System.out.println("\nDeseas ingresar otra palabra, frase o numero? [Enter para si][0 para salir]");
			opcion = sc.nextLine();

		} while (!opcion.equals("0"));
	}

	/*
	 * Analisis de complejidad temporal (Big-O):
	 *
	 * Sea n la cantidad de caracteres de la entrada.
	 *
	 * 1) Recorrido para cargar pila y cola: O(n)
	 * 2) Comparacion entre pila y cola: O(n)
	 *
	 * Complejidad temporal total: O(n)
	 *
	 * Complejidad espacial adicional:
	 * - Pila: O(n)
	 * - Cola: O(n)
	 * Total adicional: O(n)
	 */
}
