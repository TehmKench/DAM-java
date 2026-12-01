/*
 * EJERCICIO 20 · Nota máxima, mínima y final
 * Enunciado: Pide las notas de RA1, RA2, RA3 y RA4, calcula la máxima
 * entre RA1 y RA2, la mínima entre RA3 y RA4, y la nota final como
 * la media de esos dos valores, mostrando también la redondeada.
 * Conceptos: double, Math.max, Math.min, Math.round, concatenar con +.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ20 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        // Pedimos las 4 notas una a una. nextDouble() lee un número con decimales.
        System.out.print("Nota RA1: ");
        double ra1 = sc.nextDouble();
        System.out.print("Nota RA2: ");
        double ra2 = sc.nextDouble();
        System.out.print("Nota RA3: ");
        double ra3 = sc.nextDouble();
        System.out.print("Nota RA4: ");
        double ra4 = sc.nextDouble();

        // Math.max devuelve el mayor de los dos valores
        double max12 = Math.max(ra1, ra2);
        // Math.min devuelve el menor de los dos valores
        double min34 = Math.min(ra3, ra4);

        // Nota final: media de la máxima y la mínima.
        // / 2.0 (con decimal) obliga a dividir con decimales, no entera.
        double notaFinal = (max12 + min34) / 2.0;
        // Math.round redondea al entero más cercano (6.95 -> 7)
        long notaRedondeada = Math.round(notaFinal);

        // Mostramos los resultados concatenando texto y variables con +
        System.out.println("Max(RA1, RA2) = " + max12);
        System.out.println("Min(RA3, RA4) = " + min34);
        System.out.println("Nota final = " + notaFinal);
        System.out.println("Nota redondeada = " + notaRedondeada);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}
