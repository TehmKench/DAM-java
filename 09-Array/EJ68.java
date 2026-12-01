import java.util.Scanner;

public class EJ68 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*1. Crea un programa que demani una frase i separi les paraules. (String.split())*/

		System.out.println("Introdueix una frase:");
		String frase = llegir.nextLine();

		// trim() treu els espais sobrants i split("\\s+") parteix per un o més espais
		String[] paraules = frase.trim().split("\\s+");

		System.out.println("La frase té " + paraules.length + " paraules:");
		for (int i = 0; i < paraules.length; i++) {
			System.out.println((i + 1) + ". " + paraules[i]);
		}

		llegir.close();
	}
}
