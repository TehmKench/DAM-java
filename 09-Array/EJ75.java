 import java.util.Scanner;

public class EJ75 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*Exercici a classe: contar números.
		Escriu un programa que demani quants números volem entrar (n).
		A continuació que demani per teclat els n números, han de ser enters
		entre 0 i 100.
		Finalment que conti les vegades que apareix cada número i mostri els
		resultats per pantalla.*/

		int[] comptador = new int[101];

		System.out.print("Quants números vols entrar? ");
		int n = llegir.nextInt();

		for (int i = 0; i < n; i++) {
			System.out.print("Número " + (i + 1) + " (0-100): ");
			int num = llegir.nextInt();
			while (num < 0 || num > 100) {
				System.out.print("Ha de ser entre 0 i 100. Torna-ho a provar: ");
				num = llegir.nextInt();
			}
			comptador[num]++;
		}

		for (int i = 0; i < comptador.length; i++) {
			if (comptador[i] > 0) {
				System.out.println("El número " + i + " apareix " + comptador[i] + " vegades");
			}
		}

		llegir.close();
	}
}
