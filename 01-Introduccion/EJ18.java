/*
 * EJERCICIO 18 · Dígitos de un número
 * Enunciado: Pide un número de 4 dígitos y muestra cada uno de sus
 * dígitos por separado.
 * Conceptos: int, división entera (/) para quitar cifras y resto (%)
 * para quedarse con la última cifra.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ18 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner pre = new Scanner(System.in);

        // Pedimos un número de 4 dígitos
        System.out.println("Escriu un número de 4 dígits:");
        System.out.print("> ");
        int numero = pre.nextInt(); // nextInt() lee un número entero

        // / quita cifras por la derecha, % se queda con la última cifra
        int d1 = numero / 1000; // miles: quitamos las 3 últimas cifras
        int d2 = numero / 100 % 10; // centenas: quitamos 2 y nos quedamos con la última
        int d3 = numero / 10 % 10; // decenas: quitamos 1 y nos quedamos con la última
        int d4 = numero % 10; // unidades: el resto de dividir entre 10

        // Mostramos el resultado concatenando texto y variables con +
        System.out.println("Els dígits del teu número són: " + d1 + ", " + d2 + ", " + d3 + ", " + d4);

        // Cerramos el Scanner para liberar el recurso
        pre.close();
    }
}
