import java.util.Arrays;
import java.util.Scanner;

public class EJ65 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*2. Crea un programa que demani a l'usuari un llistat de 6 paraules, les guardi en una array. Duplica-la amb Array.copy(). I divideix aquesta en dues arrays (primera meitat en una, segona meitat en l'altra) amb Arrays.copyOfRange(). */

		String[] paraules = new String[6];

		for (int i = 0; i < paraules.length; i++) {
			System.out.println("Paraula " + (i + 1) + ":");
			paraules[i] = llegir.nextLine();
		}

		// Array.copy() no existeix a Java: el mètode per duplicar és Arrays.copyOf()
		String[] copia = Arrays.copyOf(paraules, paraules.length);
		System.out.println("Còpia: " + Arrays.toString(copia));

		// copyOfRange(array, inici, fi): la posició "fi" no s'inclou
		int meitat = copia.length / 2;
		String[] primeraMeitat = Arrays.copyOfRange(copia, 0, meitat);
		String[] segonaMeitat = Arrays.copyOfRange(copia, meitat, copia.length);

		System.out.println("Primera meitat: " + Arrays.toString(primeraMeitat));
		System.out.println("Segona meitat: " + Arrays.toString(segonaMeitat));

		llegir.close();
	}
}
