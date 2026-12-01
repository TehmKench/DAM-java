import java.util.Scanner;

public class EJ69 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*2. Crea un programa que donat un número de DNI en calculi la lletra i la mostri.*/

		// Les 23 lletres del DNI, en l'ordre oficial
		String lletres = "TRWAGMYFPDXBNJZSQVHLCKE";

		System.out.println("Introdueix el número del DNI (sense lletra):");
		int numero = llegir.nextInt();

		// La lletra és la que ocupa la posició (número % 23) dins la cadena
		char lletra = lletres.charAt(numero % 23);

		System.out.println("DNI complet: " + numero + lletra);

		llegir.close();
	}
}
