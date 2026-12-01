import java.util.Scanner;

/*
 * EJERCICIO 47 · Bucle for: suma de 1 hasta N
 * Enunciado: Fes un programa que demani un número a l'usuari i faci la suma
 * dels números de l'1 fins al demanat i mostri el resultat.
 */
public class EJ47 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escriu un número: ");
        int n = sc.nextInt();

        // Acumulador: empieza en 0 y va guardando la suma
        int suma = 0;
        for (int i = 1; i <= n; i++) {
            suma = suma + i;
        }

        System.out.println("La suma és: " + suma);

        sc.close();
    }
}
