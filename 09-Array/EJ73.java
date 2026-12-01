import java.util.Scanner;

public class EJ73 {

	public static void main(String[] args) {
		Scanner llegir = new Scanner(System.in);

		/*Exercici a classe: calculadora de matrius.
		Crea un menú d'opcions per una matriu del tipus 4x4 amb els següents apartats,
		que l'usuari vagi escollint opcions fins que esculli sortir:
		1. Omplir els números de la matriu (usuari introduirà els valors)
		2. Sumar els valors d'una fila (usuari escollirà la fila)
		3. Sumar els valors d'una columna (usuari escollirà la columna)
		4. Sumar els valors de la diagonal principal
		5. Sumar els valors de la diagonal invertida
		6. Fer la mitja de tots els valors de la matriu
		7. Sortir*/

		int[][] matriu = new int[4][4];
		int opcio = 0;

		// El menú es repeteix fins que l'usuari tria sortir (7)
		while (opcio != 7) {
			System.out.println();
			System.out.println("1. Omplir la matriu");
			System.out.println("2. Sumar una fila");
			System.out.println("3. Sumar una columna");
			System.out.println("4. Sumar la diagonal principal");
			System.out.println("5. Sumar la diagonal invertida");
			System.out.println("6. Mitjana de la matriu");
			System.out.println("7. Sortir");
			System.out.println("Escull una opció:");
			opcio = llegir.nextInt();

			int suma = 0;

			switch (opcio) {
			case 1:
				for (int i = 0; i < 4; i++) {
					for (int j = 0; j < 4; j++) {
						System.out.println("Valor de la posició [" + i + "][" + j + "]:");
						matriu[i][j] = llegir.nextInt();
					}
				}
				break;

			case 2:
				System.out.println("Quina fila vols sumar? (0-3)");
				int fila = llegir.nextInt();
				// La fila no canvia, anem recorrent les columnes
				for (int j = 0; j < 4; j++) {
					suma = suma + matriu[fila][j];
				}
				System.out.println("La suma de la fila " + fila + " és " + suma);
				break;

			case 3:
				System.out.println("Quina columna vols sumar? (0-3)");
				int columna = llegir.nextInt();
				// La columna no canvia, anem recorrent les files
				for (int i = 0; i < 4; i++) {
					suma = suma + matriu[i][columna];
				}
				System.out.println("La suma de la columna " + columna + " és " + suma);
				break;

			case 4:
				// Diagonal principal: [0][0], [1][1], [2][2], [3][3]
				for (int i = 0; i < 4; i++) {
					suma = suma + matriu[i][i];
				}
				System.out.println("La suma de la diagonal principal és " + suma);
				break;

			case 5:
				// Diagonal invertida: [0][3], [1][2], [2][1], [3][0]
				for (int i = 0; i < 4; i++) {
					suma = suma + matriu[i][3 - i];
				}
				System.out.println("La suma de la diagonal invertida és " + suma);
				break;

			case 6:
				for (int i = 0; i < 4; i++) {
					for (int j = 0; j < 4; j++) {
						suma = suma + matriu[i][j];
					}
				}
				// Dividim entre 16.0 perquè la mitjana tingui decimals
				System.out.println("La mitjana de la matriu és " + suma / 16.0);
				break;

			case 7:
				System.out.println("Adéu!");
				break;

			default:
				System.out.println("Opció incorrecta.");
			}
		}

		llegir.close();
	}
}
