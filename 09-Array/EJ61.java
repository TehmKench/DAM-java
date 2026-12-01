import java.util.Scanner;

public class EJ61 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*1. Crea un programa que emmagatzemi les posicions dels seients de l'aula amb el nom de cada persona que ocupa la posició. Finalment, que mostri cada posició i el nom de la persona. */

		System.out.println("Quants seients té l'aula?");
		int numSeients = llegir.nextInt();
		llegir.nextLine(); // treu l'Enter pendent

		String[] seients = new String[numSeients]; // la posició és l'índex de l'array

		for (int i = 0; i < seients.length; i++) {
			System.out.println("Qui seu al seient " + (i + 1) + "?");
			seients[i] = llegir.nextLine();
		}

		System.out.println("--- Seients de l'aula ---");
		for (int i = 0; i < seients.length; i++) {
			System.out.println("Seient " + (i + 1) + ": " + seients[i]);
		}

		llegir.close();
	}
}
