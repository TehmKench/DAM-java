/*
 * EJERCICIO 30 · Switch: àrees de figures
 * Enunciat: llista diverses figures geomètriques, l'usuari escull de quina vol
 * calcular l'àrea i el programa demana les mesures segons la figura escollida.
 */
import java.util.Scanner;

public class EJ30 {
    public static void main(String[] args) {
        Scanner pre = new Scanner(System.in);

        // Menú de figuras: el usuario escribe el número de la opción.

        System.out.println("Escull una figura:\n 1. Quadrat\n 2. Triangle\n 3. Esfera");
        int figura = pre.nextInt();

        switch (figura) {
            case 1:
                // Cuadrado: área = lado × lado.
                System.out.println("Digues la longitud d'un costat");
                float costat = pre.nextFloat();
                System.out.println("L'àrea és: " + (costat * costat));
                break;
            case 2:
                // Triángulo: área = base × altura / 2.
                System.out.println("Digues la base i l'altura");
                float base = pre.nextFloat();
                float altura = pre.nextFloat();
                System.out.println("L'àrea és: " + (base * altura / 2));
                break;
            case 3:
                // Superfície de l'esfera: 4·π·r² = π·d²
                System.out.println("Digues el seu diàmetre");
                float diametre = pre.nextFloat();
                System.out.println("L'àrea és: " + (Math.PI * diametre * diametre));
                break;
            default:
                // Opción que no está en el menú.
                System.out.println("No és una opció vàlida");
                break;
        }

        // Cerramos el Scanner para liberar el recurso.
        pre.close();
    }
}
