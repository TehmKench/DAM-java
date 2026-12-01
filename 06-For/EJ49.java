import java.util.Scanner;

/*
 * EJERCICIO 49 · Bucle for: factorial
 * Enunciado: Fes un programa que calculi el factorial d'un número que
 * l'usuari hagi introduït per teclat.
 *   - Factorial: n! = 1 · 2 · 3 · ... · n
 */
public class EJ49 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escriu un número: ");
        int n = sc.nextInt();

        // Acumulador de la multiplicación: empieza en 1 (con 0 se quedaría siempre a 0)
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial = factorial * i;
        }

        System.out.println("El factorial de " + n + " és: " + factorial);

        sc.close();
    }
}
