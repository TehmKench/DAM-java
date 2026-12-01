import java.util.Arrays;

public class EJ71 {

	public static void main(String[] args) {

		/*4. Donat un array de números de 5 posicions amb els valors {1,2,3,4,5}, guarda els valors en un altre array però invertits, és a dir, {5,4,3,2,1}.*/

		int[] original = { 1, 2, 3, 4, 5 };
		int[] invertit = new int[original.length];

		// La posició i de l'original va a la posició (length - 1 - i) del nou array
		for (int i = 0; i < original.length; i++) {
			invertit[original.length - 1 - i] = original[i];
		}

		System.out.println("Original: " + Arrays.toString(original));
		System.out.println("Invertit: " + Arrays.toString(invertit));
	}
}
