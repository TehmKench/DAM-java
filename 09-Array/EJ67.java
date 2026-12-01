import java.util.Scanner;

public class EJ67 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*Exercici a classe: array de caràcters de la 'A' a la 'Z'. Demanar posicions i afegir la lletra a una cadena. Si la posició no existeix, mostrar error. Acabar amb -1 i mostrar la cadena resultant.*/

		char[] lletres = new char[26];
		for (int i = 0; i < lletres.length; i++) {
			lletres[i] = (char) ('A' + i);
		}

		String cadena = "";
		int posicio = 0;

		while (posicio != -1) {
			System.out.print("Introdueix una posició (-1 per acabar): ");
			posicio = llegir.nextInt();

			if (posicio >= 0 && posicio < lletres.length) {
				cadena = cadena + lletres[posicio];
			} else if (posicio != -1) {
				System.out.println("Error, insereixi un altre número");
			}
		}

		System.out.println("Cadena resultant: " + cadena);

		llegir.close();
	}
}
