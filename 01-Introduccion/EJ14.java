/*
 * EJERCICIO 14 · Media de tres números entre 2
 * Enunciado: Pide 3 números enteros por teclado, los suma y muestra
 * el resultado de dividir esa suma entre 2 con 2 decimales.
 *   - Fórmula: resultado = suma / 2.0
 * Conceptos: int, casting a float, printf con %d y %.2f.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

class EJ14 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner scanner = new Scanner(System.in);

        // Pedimos los 3 números de una vez, separados por espacios o Enters
        System.out.print("Introduce 3 números enteros: ");
        int num1 = scanner.nextInt(); // nextInt() lee un número entero
        int num2 = scanner.nextInt();
        int num3 = scanner.nextInt();

        // Sumamos los tres enteros
        int suma = num1 + num2 + num3;
        // (float) convierte la suma a decimal antes de dividir, si no la división sería entera y perdería decimales
        float resultado = (float) suma / 2;

        // %d escribe un entero, %.2f escribe un decimal con 2 decimales
        System.out.printf("El resultado de (%d + %d + %d) / 2 es: %.2f", num1, num2, num3, resultado);
        // Cerramos el Scanner para liberar el recurso
        scanner.close();
    }
}
