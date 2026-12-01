import java.util.Scanner;

public class EJ70 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*3. Crea un programa que demani un número a l'usuari i digui si és cap-i-cua (que comenci i acabi igual). Pots utilitzar Character.getNumericValue(cadena.charAt(posició)).*/

		System.out.println("Introdueix un número:");
		String cadena = llegir.nextLine();

		// Comparem el primer dígit amb l'últim, el segon amb el penúltim, etc.
		boolean capICua = true;
		int inici = 0;
		int fi = cadena.length() - 1;

		while (inici < fi) {
			int digitInici = Character.getNumericValue(cadena.charAt(inici));
			int digitFi = Character.getNumericValue(cadena.charAt(fi));

			if (digitInici != digitFi) {
				capICua = false;
				break;
			}

			inici++;
			fi--;
		}

		if (capICua) {
			System.out.println(cadena + " és cap-i-cua.");
		} else {
			System.out.println(cadena + " NO és cap-i-cua.");
		}

		llegir.close();
	}
}
