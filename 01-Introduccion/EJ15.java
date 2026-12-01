/*
 * EJERCICIO 15 · Suma con formato de columna
 * Enunciado: Pide dos números por teclado, súmalos con 999 y muestra
 * la operación en formato de columna alineada a la derecha.
 * Conceptos: int, printf con ancho (%8d) y salto de línea (%n).
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ15 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce dos numeros: ");
        int num1 = scanner.nextInt(); // nextInt() lee un número entero
        int num2 = scanner.nextInt();

        // Sumamos los dos números más 999
        int suma = num1 + num2 + 999;

        System.out.println("El resultado de la suma es: ");
        // %8d escribe el número en 8 espacios de ancho, alineado a la derecha
        // %n salta de línea
        System.out.printf("%8d%n", num1);
        System.out.printf("+%7d%n", num2);
        System.out.printf("+%7d%n", 999);
        System.out.println("--------");
        System.out.printf("%8d%n", suma);

        // Cerramos el Scanner para liberar el recurso
        scanner.close();
    }
}
