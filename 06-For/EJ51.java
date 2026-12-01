/*
 * EJERCICIO 51 · Tabla de multiplicar (for)
 * Enunciado: Haz un programa que muestre la tabla de multiplicar de los
 * números del 1 al 10, con los resultados del 1 al 10.
 * Conceptos: bucle for, bucles anidados.
 */

public class EJ51 {

    public static void main(String[] args) {

        // Bucle exterior: el número de la tabla (1..10)
        for (int n = 1; n <= 10; n++) {
            System.out.println("Tabla del " + n);

            // Bucle interior: el multiplicador (1..10)
            for (int i = 1; i <= 10; i++) {
                System.out.println(n + " x " + i + " = " + (n * i));
            }

            // Línea en blanco para separar una tabla de la siguiente
            System.out.println();
        }
    }
}
