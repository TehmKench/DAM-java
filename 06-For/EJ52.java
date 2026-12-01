/*
 * EJERCICIO 52 · Rectángulo de asteriscos (for)
 * Enunciado: Haz un programa que pida dos números y dibuje un rectángulo
 * de asteriscos con las dimensiones pedidas.
 * Conceptos: leer por teclado, bucle for, bucles anidados.
 */

public class EJ52 {

    public static void main(String[] args) {

        int filas, columnas;

        System.out.print("Introduce el número de filas: ");
        filas = Integer.parseInt(System.console().readLine());

        System.out.print("Introduce el número de columnas: ");
        columnas = Integer.parseInt(System.console().readLine());

        // Una vuelta del bucle exterior = una fila
        for (int f = 0; f < filas; f++) {

            // El bucle interior escribe los asteriscos de esa fila, sin salto de línea
            for (int c = 0; c < columnas; c++) {
                System.out.print("*");
            }

            // Al terminar la fila, saltamos de línea
            System.out.println();
        }
    }
}
