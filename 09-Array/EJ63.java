import java.util.Scanner;

public class EJ63 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*3. Crea un programa que d'una llista de 10 nombres enters, mostri els que són més grans que 0 i pari si en troba un igual a 0. */

		int[] nombres = new int[10];

		for (int i = 0; i < nombres.length; i++) {
			System.out.println("Nombre " + (i + 1) + ":");
			nombres[i] = llegir.nextInt();
		}

		System.out.println("Nombres més grans que 0:");
		for (int i = 0; i < nombres.length; i++) {
			if (nombres[i] == 0) {
				System.out.println("He trobat un 0 a la posició " + (i + 1) + ". Paro.");
				break; // surt del for encara que no hagi acabat les voltes
			}
			if (nombres[i] > 0) {
				System.out.println(nombres[i]);
			}
		}

		llegir.close();
	}
}


