/*
 * EJERCICIO 10 · Calculadora
 * Enunciado: Pide al usuario dos números por teclado y muestra
 * su suma, su resta, su multiplicación y su división.
 *   Pista: usa la clase Scanner para leer los dos números.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ10 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        System.out.println("=== CALCULADORA ===");

        // Usamos double para que la división dé decimales (10 / 4 = 2.5)
        System.out.print("Introduce el primer número: ");
        double num1 = sc.nextDouble();

        System.out.print("Introduce el segundo número: ");
        double num2 = sc.nextDouble();

        // Hacemos las cuatro operaciones con los mismos dos números
        double suma = num1 + num2;
        double resta = num1 - num2;
        double multiplicacion = num1 * num2;
        double division = num1 / num2; // Ojo: si num2 es 0 sale Infinity o NaN

        // Mostramos los resultados
        System.out.println("Suma: " + num1 + " + " + num2 + " = " + suma);
        System.out.println("Resta: " + num1 + " - " + num2 + " = " + resta);
        System.out.println("Multiplicación: " + num1 + " * " + num2 + " = " + multiplicacion);
        System.out.println("División: " + num1 + " / " + num2 + " = " + division);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}
