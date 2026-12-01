/*
 * EJERCICIO 31 · Switch: menú
 * Enunciat: dona les opcions anteriors (notes, calculadora, àrees) perquè
 * l'usuari esculli quin programa vol fer.
 */
import java.util.Scanner;

public class EJ31 {
    public static void main(String[] args) {
        Scanner pre = new Scanner(System.in);

        // Menú principal: el usuario elige qué programa ejecutar.

        System.out.println("Quin programa vols fer?\n 1. Notes\n 2. Calculadora\n 3. Càlcul d'àrees");
        int programa = pre.nextInt();

        // switch dentro de switch: cada case del menú tiene su propio switch
        switch (programa) {
            case 1:
                // Programa 1: nota a texto (suspenso, aprobado, notable, excelente).
                System.out.println("Posa la teva nota sense decimals");
                int nota = pre.nextInt();
                // Varios valores en un mismo case separados por comas.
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
                        System.out.println("No és un número vàlid");
                        break;
                }
                break;

            case 2:
                // Programa 2: calculadora con dos números y un operador.
                System.out.println("Digues el primer número per operar");
                int num1 = pre.nextInt();
                System.out.println("Digues el segon número per operar");
                int num2 = pre.nextInt();
                pre.nextLine(); // limpia el salto de línea que deja nextInt()
                System.out.println("Quin tipus d'operació vols fer? (+ - * /)");
                String signe = pre.nextLine();
                // switch con String: compara el texto del operador.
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
                        // Evitamos dividir entre 0.
                        if (num2 == 0) {
                            System.out.println("No es pot dividir entre 0");
                        } else {
                            System.out.println("Resultat: " + (num1 / num2));
                        }
                        break;
                    default:
                        System.out.println("Operació no vàlida");
                        break;
                }
                break;

            case 3:
                // Programa 3: área de una figura (cuadrado, triángulo o esfera).
                System.out.println("Escull una figura:\n 1. Quadrat\n 2. Triangle\n 3. Esfera");
                int figura = pre.nextInt();
                switch (figura) {
                    case 1:
                        System.out.println("Digues la longitud d'un costat");
                        float costat = pre.nextFloat();
                        System.out.println("L'àrea és: " + (costat * costat));
                        break;
                    case 2:
                        System.out.println("Digues la base i l'altura");
                        float base = pre.nextFloat();
                        float altura = pre.nextFloat();
                        System.out.println("L'àrea és: " + (base * altura / 2));
                        break;
                    case 3:
                        // Superficie de la esfera: 4·π·r² = π·d²
                        System.out.println("Digues el seu diàmetre");
                        float diametre = pre.nextFloat();
                        System.out.println("L'àrea és: " + (Math.PI * diametre * diametre));
                        break;
                    default:
                        System.out.println("No és una opció vàlida");
                        break;
                }
                break;

            default:
                // Opción de menú no existente.
                System.out.println("Opció no vàlida");
                break;
        }

        // Cerramos el Scanner para liberar el recurso.
        pre.close();
    }
}
