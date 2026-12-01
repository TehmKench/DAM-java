import java.util.Arrays;
import java.util.Scanner;

public class EJ64 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*1. Crea un programa que demani a l'usuari 5 números i els guardi en una array. Mostra els números ordenats. Prova de fer-ho manualment i prova-ho utilitzant Arrays.sort(). */

		int[] numeros = new int[5];

		for (int i = 0; i < numeros.length; i++) {
			System.out.println("Número " + (i + 1) + ":");
			numeros[i] = llegir.nextInt();
		}

		// Dues còpies per ordenar de les dues maneres sense tocar l'original
		int[] manual = Arrays.copyOf(numeros, numeros.length);
		int[] ambSort = Arrays.copyOf(numeros, numeros.length);

		// Manualment: mètode de la bombolla, a cada volta el més gran va al final
		for (int i = 0; i < manual.length - 1; i++) {
			for (int j = 0; j < manual.length - 1 - i; j++) {
				if (manual[j] > manual[j + 1]) {
					int aux = manual[j];
					manual[j] = manual[j + 1];
					manual[j + 1] = aux;
				}
			}
		}
		System.out.println("Ordenats manualment: " + Arrays.toString(manual));

		Arrays.sort(ambSort);
		System.out.println("Ordenats amb Arrays.sort(): " + Arrays.toString(ambSort));

		llegir.close();
	}
}
