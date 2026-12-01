/*
 * EJERCICIO 17 · Nombre y apellidos
 * Enunciado: Pide el nombre y los dos apellidos, muestra el nombre
 * en mayúsculas, los apellidos en minúsculas y si los apellidos son iguales.
 * Conceptos: nextLine, toUpperCase, toLowerCase, equals para comparar Strings.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ17 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner pre = new Scanner(System.in);

        // Llegim nom i els dos cognoms (nextLine llegeix la línia sencera)
        System.out.println("Introdueix el teu nom i cognoms:");
        System.out.print("> ");
        String nom = pre.nextLine();
        System.out.print("> ");
        String cognom1 = pre.nextLine();
        System.out.print("> ");
        String cognom2 = pre.nextLine();

        // toUpperCase() -> passa a majúscules, toLowerCase() -> passa a minúscules
        String nomMaj = nom.toUpperCase();
        String cognom1Min = cognom1.toLowerCase();
        String cognom2Min = cognom2.toLowerCase();

        // equals() compara el contingut de dos Strings (mai amb ==)
        // Comparem en minúscules perquè "Vila" i "vila" comptin com a iguals
        boolean cognomsIguals = cognom1Min.equals(cognom2Min);

        // Mostramos el resultado concatenando texto y variables con +
        System.out.println("Benvinguda " + nomMaj + " " + cognom1Min + " " + cognom2Min
                + ", cognoms iguals: " + cognomsIguals);

        // Cerramos el Scanner para liberar el recurso
        pre.close();
    }
}
