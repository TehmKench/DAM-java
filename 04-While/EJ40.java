import java.util.Scanner;

/*
 * EJERCICIO 40 · Bucle while: suma, producto y media de los pares entre dos límites
 * Enunciado: calcular la suma, el producto y la media solo de los números pares
 * que hay entre dos límites que se piden por teclado.
 */
public class EJ40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pedimos los dos límites (el primero tiene que ser menor que el segundo)
        System.out.print("Escriu el límit inferior: ");
        int inicio = sc.nextInt();
        System.out.print("Escriu el límit superior: ");
        int fin = sc.nextInt();

        int suma = 0;      // la suma empieza en 0
        int producte = 1;  // el producto empieza en 1 (si empezara en 0 siempre daría 0)
        int quants = 0;    // cuenta cuántos pares hay, lo necesitamos para la media

        int i = inicio;    // contador: empieza en el primer límite

        // Repetimos mientras no pasemos del segundo límite
        while (i <= fin) {
            // Un número es par si al dividirlo entre 2 sobra 0
            if (i % 2 == 0) {
                suma = suma + i;
                producte = producte * i;
                quants++;
            }
            i++; // pasamos al siguiente número
        }

        System.out.println("Suma: " + suma);
        System.out.println("Producte: " + producte);
        // Media = suma entre cuántos números hay (con 2.0 en vez de 2 saldrían decimales)
        System.out.println("Mitja: " + (double) suma / quants);

        sc.close();
    }
}
