/*
 * EJERCICIO 19 · Buscar letra en palabra
 * Enunciado: Pide una palabra y una letra por teclado y muestra
 * en qué posición aparece la letra dentro de la palabra.
 *   Pista: indexOf devuelve -1 si la letra no aparece.
 * Conceptos: next(), charAt(0), indexOf, concatenar con +.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ19 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner nose = new Scanner(System.in);

        // next() lee una palabra (hasta el primer espacio)
        System.out.print("Introdueix una paraula: ");
        String paraula = nose.next();

        // next() lee el texto y charAt(0) se queda con su primera letra
        System.out.print("Introdueix una lletra: ");
        char lletra = nose.next().charAt(0);

        // indexOf busca la letra y devuelve su posición (0 = primera).
        // Si no la encuentra devuelve -1.
        int posicio = paraula.indexOf(lletra);

        // Mostramos el resultado concatenando texto y variables con +
        System.out.println("La lletra " + lletra + " apareix a la posició: " + posicio + " de la paraula: " + paraula);

        // Cerramos el Scanner para liberar el recurso
        nose.close();
    }
}
