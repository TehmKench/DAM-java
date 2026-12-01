import java.util.Arrays;

public class EJ72 {

	public static void main(String[] args) {

		/*5. Fes un programa que ompli automàticament un array de números (Arrays.fill).*/

		// Arrays.fill() posa el mateix valor a totes les posicions de l'array
		int[] numeros = new int[10];
		Arrays.fill(numeros, 7);

		System.out.println("Array omplert automàticament: " + Arrays.toString(numeros));
	}
}
