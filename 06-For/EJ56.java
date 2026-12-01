/*
 * EJERCICIO 56 · Número primo (for)
 * Enunciado: Escribe un algoritmo que compruebe si un número n es primo o no
 * (un número primo solo tiene como divisores el 1 y él mismo).
 */

public class EJ56 {

    public static void main(String[] args) {

        // Pedimos el número
        System.out.print("Introduce un número: ");
        int n = Integer.parseInt(System.console().readLine());

        // Aquí contamos cuántos divisores tiene
        int divisores = 0;

        // Probamos todos los números del 1 hasta n
        for (int i = 1; i <= n; i++) {

            // Si el resto es 0, i es un divisor de n
            if (n % i == 0) {
                divisores++;
            }
        }

        // Si solo tiene 2 divisores (el 1 y él mismo), es primo
        if (divisores == 2) {
            System.out.println(n + " es primo");
        } else {
            System.out.println(n + " no es primo");
        }
    }
}
