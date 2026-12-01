/*
 * EJERCICIO 34 · Conversor de euros a dólares o libras
 * Enunciado: pedir una cantidad en euros y la moneda de destino, y mostrar
 * el cambio usando un switch.
 */
import java.util.Scanner;

public class EJ34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Tipos de cambio fijos (final = constantes que no cambian).
        final double EUR_A_USD = 1.16; // pon el cambio del día
        final double EUR_A_GBP = 0.87;

        System.out.print("Quantitat en euros: ");
        double euros = sc.nextDouble();
        System.out.print("Moneda (d = dòlars, l = lliures): ");
        // Leemos una palabra, la pasamos a minúscula y nos quedamos con la primera letra.
        char moneda = sc.next().toLowerCase().charAt(0);

        // switch sobre un char: cada case es una moneda.
        switch (moneda) {
            case 'd':
                // %.2f muestra el número con 2 decimales; %n es el salto de línea.
                System.out.printf("%.2f € = %.2f $%n", euros, euros * EUR_A_USD);
                break;
            case 'l':
                System.out.printf("%.2f € = %.2f £%n", euros, euros * EUR_A_GBP);
                break;
            default:
                System.out.println("Moneda no vàlida");

            // OJO: el close() está dentro del default (queda tras él sin break),
            // por eso solo se ejecuta cuando la moneda no es válida.
            sc.close();

        }
    }
}
