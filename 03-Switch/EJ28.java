/*
 * EJERCICIO 28 · Switch: nota a texto
 * Enunciat: donada una nota, que digui l'equivalència en suspès, aprovat,
 * notable o excel·lent.
 */
import java.util.Scanner;

public class EJ28 {
    public static void main(String[] args) {
        Scanner pre = new Scanner(System.in);

        // Pedimos la nota (entera) al usuario.

        System.out.println("Posa la teva nota sense decimals");
        int nota = pre.nextInt();

        // Varios valores en un mismo case separados por comas
        switch (nota) {
            case 0, 1, 2, 3, 4:
                System.out.println("Està suspès");
                break;
            case 5, 6:
                System.out.println("És un aprovat");
                break;
            case 7, 8:
                System.out.println("És un notable");
                break;
            case 9, 10:
                System.out.println("És un excel·lent");
                break;
            default:
                // Cualquier valor que no sea 0-10.
                System.out.println("No és un número vàlid");
                break;
        }

        // Cerramos el Scanner para liberar el recurso.
        pre.close();
    }
}
