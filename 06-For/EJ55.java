/*
 * EJERCICIO 55 · Positivos, negativos, suma y media (for)
 * Enunciado: Lee varios números enteros. Di cuántos positivos y cuántos
 * negativos hay, la suma y la media.
 */

public class EJ55 {

    public static void main(String[] args) {

        int positivos = 0;
        int negativos = 0;
        int suma = 0;

        // Preguntamos cuántos números va a meter
        System.out.print("¿Cuántos números? ");
        int cantidad = Integer.parseInt(System.console().readLine());

        // Repetimos tantas veces como números
        for (int i = 0; i < cantidad; i++) {
            
            System.out.print("Número: ");
            int numero = Integer.parseInt(System.console().readLine());

            if (numero > 0) {
                positivos++;
            }
            if (numero < 0) {
                negativos++;
            }

            suma = suma + numero;
        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Suma: " + suma);
        System.out.println("Media: " + (double) suma / cantidad);
    }
}
