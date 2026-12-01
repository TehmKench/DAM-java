/*
 * EJERCICIO 29 · Switch: calculadora
 * Enunciat: simula una calculadora; demana 2 números i quina operació vols fer,
 * fa l'operació i mostra el resultat.
 */
import java.util.Scanner;

public class EJ29 {
    public static void main(String[] args) {
        Scanner pre = new Scanner(System.in);

        // Pedimos los dos números y la operación.

        System.out.println("Digues el primer número per operar");
        int num1 = pre.nextInt();
        System.out.println("Digues el segon número per operar");
        int num2 = pre.nextInt();
        pre.nextLine(); // limpia el salto de línea que deja nextInt()
        System.out.println("Quin tipus d'operació vols fer? (+ - * /)");
        String signe = pre.nextLine();

        // switch con String: compara el texto del operador
        switch (signe) {
            case "+":
                System.out.println("Resultat: " + (num1 + num2));
                break;
            case "-":
                System.out.println("Resultat: " + (num1 - num2));
                break;
            case "*":
                System.out.println("Resultat: " + (num1 * num2));
                break;
            case "/":
                // Evitamos dividir entre 0, que daría error.
                if (num2 == 0) {
                    System.out.println("No es pot dividir entre 0");
                } else {
                    System.out.println("Resultat: " + (num1 / num2));
                }
                break;
            default:
                // El operador escrito no es ninguno de + - * /.
                System.out.println("Operació no vàlida");
                break;
        }

        // Cerramos el Scanner para liberar el recurso.
        pre.close();
    }
}
