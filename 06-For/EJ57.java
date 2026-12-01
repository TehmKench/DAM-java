/*
 * EJERCICIO 57 · FizzBuzz (for)
 * Enunciado: Cuenta del 1 hasta un número pedido por teclado.
 * Múltiplos de 3 -> "Fizz", de 5 -> "Buzz", de 3 y 5 -> "FizzBuzz".
 * El resto se escribe tal cual.
 */

public class EJ57 {

    public static void main(String[] args) {

        // Pedimos hasta qué número contar
        System.out.print("¿Hasta qué número? ");
        int limite = Integer.parseInt(System.console().readLine());

        // Contamos del 1 al límite
        for (int i = 1; i <= limite; i++) {

            // Primero el de 3 y 5, si no nunca llegaría a FizzBuzz
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
