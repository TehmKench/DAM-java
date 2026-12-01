/*
 * EJERCICIO 53 · Triángulo de asteriscos (for)
 * Enunciado: Haz un programa que pida un número y muestre un triángulo
 * hecho con asteriscos que tenga tantas filas como el número indicado.
 * (Para que sea un triángulo hay que incrementar o reducir el número de
 * asteriscos por fila.)
 * Conceptos: leer por teclado, bucle for, bucles anidados.
 */

public class EJ53 {

    public static void main(String[] args) {

        int filas;

        System.out.print("Introduce el número de filas: ");
        filas = Integer.parseInt(System.console().readLine());

        // La fila número "fila" tiene "fila" asteriscos: 1, 2, 3, ... hasta "filas"
        for (int fila = 1; fila <= filas; fila++) {
            for (int c = 0; c < fila; c++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
