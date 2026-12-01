/*
 * EJERCICIO 32 · Switch: menú del restaurante
 * Enunciado: el menú del día incluye primer plato, segundo plato, postre y
 * bebida. El programa pide al usuario que elija uno de cada y al final
 * muestra el menú completo que ha pedido.
 */
import java.util.Scanner;

public class EJ32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Aquí guardamos lo que elige el usuario para mostrarlo al final
        String primero = "";
        String segundo = "";
        String postre = "";
        String bebida = "";

        System.out.println("=== MENÚ DEL DÍA ===");

        // 1) PRIMER PLATO
        System.out.println("--\n Primer plato ---");
        System.out.println("1. Ensalada mixta");
        System.out.println("2. Sopa de fideos");
        System.out.println("3. Macarrones con tomate");
        System.out.print("Elige tu primer plato: ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                primero = "Ensalada mixta";
                break; // el break solo sale de ESTE switch, el programa sigue
            case 2:
                primero = "Sopa de fideos";
                break;
            case 3:
                primero = "Macarrones con tomate";
                break;
            default:
                primero = "Plato no válido";
        }

        // 2) SEGUNDO PLATO
        System.out.println("\n--- Segundo plato ---");
        System.out.println("1. Filete con patatas");
        System.out.println("2. Merluza a la plancha");
        System.out.println("3. Pollo asado");
        System.out.print("Elige tu segundo plato: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                segundo = "Filete con patatas";
                break;
            case 2:
                segundo = "Merluza a la plancha";
                break;
            case 3:
                segundo = "Pollo asado";
                break;
            default:
                segundo = "Plato no válido";
        }

        // 3) POSTRE
        System.out.println("\n--- Postre ---");
        System.out.println("1. Flan");
        System.out.println("2. Helado de chocolate");
        System.out.println("3. Fruta del tiempo");
        System.out.print("Elige tu postre: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                postre = "Flan";
                break;
            case 2:
                postre = "Helado de chocolate";
                break;
            case 3:
                postre = "Fruta del tiempo";
                break;
            default:
                postre = "Postre no válido";
        }

        // 4) BEBIDA
        System.out.println("\n--- Bebida ---");
        System.out.println("1. Agua");
        System.out.println("2. Refresco");
        System.out.println("3. Zumo de naranja");
        System.out.print("Elige tu bebida: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                bebida = "Agua";
                break;
            case 2:
                bebida = "Refresco";
                break;
            case 3:
                bebida = "Zumo de naranja";
                break;
            default:
                bebida = "Bebida no válida";
        }

        // Resumen del menú completo
        System.out.println("\n=== TU MENÚ ===");
        System.out.println("Primero: " + primero);
        System.out.println("Segundo: " + segundo);
        System.out.println("Postre:  " + postre);
        System.out.println("Bebida:  " + bebida);

        sc.close();
    }
}
