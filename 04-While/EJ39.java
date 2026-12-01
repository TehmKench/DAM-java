/*
 * EJERCICIO 39 · Bucle while: suma, producto y media del 1 al 10
 * Enunciado: con un while, calcular la suma, el producto y la media de los
 * números del 1 al 10.
 */
public class EJ39 {
    public static void main(String[] args) {
        int suma = 0;      // acumulador de la suma (empieza en 0)
        int producte = 1;  // acumulador del producto (empieza en 1, no en 0)
        int i = 1;         // contador del bucle

        // Se repite mientras i valga 10 o menos.
        while (i <= 10) {
            suma = suma + i;
            producte = producte * i;
            i++; // sin esto el bucle sería infinito
        }

        System.out.println("Suma: " + suma);
        System.out.println("Producte: " + producte);
        // Dividimos entre 10.0 (decimal) para que la media conserve los decimales.
        System.out.println("Mitja: " + suma / 10.0);
    }
}
