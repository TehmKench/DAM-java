/*
 * EJERCICIO 16 · Ciudades y código ASCII
 * Enunciado: Pide 3 ciudades y muéstralas en una tabla numerada.
 * Después pide un código ASCII (0-127) y muestra su carácter.
 * Conceptos: nextLine, printf con %-15s %5d %n, casting a (char).
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ16 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner pre = new Scanner(System.in);

        // Llegim tres ciutats (nextLine llegeix la línia sencera, amb espais)
        System.out.println("Digues un nom de una ciutat");
        String ciu1 = pre.nextLine();

        System.out.println("Digues un altre ciutat");
        String ciu2 = pre.nextLine();

        System.out.println("Digues una tercera ciutat");
        String ciu3 = pre.nextLine();

        // Taula amb format:
        // %-15s -> String en 15 espais d'ample, alineat a l'esquerra (el "-")
        // %5d   -> enter en 5 espais d'ample, alineat a la dreta
        // %n    -> salt de línia
        System.out.printf("-------------------------%n");
        System.out.printf("| %-15s %5d |%n", ciu1, 1);
        System.out.printf("| %-15s %5d |%n", ciu2, 2);
        System.out.printf("| %-15s %5d |%n", ciu3, 3);
        System.out.printf("-------------------------%n");

        // Llegim un codi ASCII i el convertim al seu caràcter
        System.out.print("Introdueix un codi ASCII (0-127): ");
        int codi = pre.nextInt(); // nextInt() lee un número entero
        // El cast (char) transforma el número en el caràcter corresponent
        System.out.println("La representació és: " + (char) codi);

        // Cerramos el Scanner para liberar el recurso
        pre.close();
    }
}
