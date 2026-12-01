/*
 * EJERCICIO 36 · Contar las cifras de un número
 * Enunciado: pedir un número entre 0 y 99999 y decir cuántas cifras tiene.
 */
import java.util.Scanner;

public class EJ36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdueix un nombre entre 0 i 99999: ");
        int n = sc.nextInt();

        if (n < 0 || n > 99999) {
            // Fuera del rango permitido.
            System.out.println("Error: el nombre està fora del rang");
        } else {

            int xifres;

            // Comparamos con las potencias de 10 de menor a mayor.
            if (n < 10) {
                xifres = 1;
            } else if (n < 100) {
                xifres = 2;
            } else if (n < 1000) {
                xifres = 3;
            } else if (n < 10000) {
                xifres = 4;
            } else {
                xifres = 5;
            }
            System.out.println("El nombre " + n + " té " + xifres + " xifres");
        }
        sc.close();
    }
}
