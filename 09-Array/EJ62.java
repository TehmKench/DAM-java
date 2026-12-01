import java.util.Scanner;

public class EJ62 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*2. Crea un programa que guardi les edats d'un grup de 5 persones, que en calculi la mitjana i en digui l'edat més gran i la més petita. */

		int[] edats = new int[5];

		for (int i = 0; i < edats.length; i++) {
			System.out.println("Edat de la persona " + (i + 1) + ":");
			edats[i] = llegir.nextInt();
		}

		int suma = 0;
		int mesGran = edats[0]; // comencem amb la primera i comparem amb la resta
		int mesPetita = edats[0];

		for (int i = 0; i < edats.length; i++) {
			suma = suma + edats[i];
			if (edats[i] > mesGran) {
				mesGran = edats[i];
			}
			if (edats[i] < mesPetita) {
				mesPetita = edats[i];
			}
		}

		double mitjana = (double) suma / edats.length; // el cast evita que la divisió talli els decimals

		System.out.println("Mitjana: " + mitjana);
		System.out.println("Edat més gran: " + mesGran);
		System.out.println("Edat més petita: " + mesPetita);

		llegir.close();
	}
}
