/*
 * EJERCICIO 11 · Cuatro números con salto de línea
 * Enunciado: Pide al usuario 4 números por teclado y luego muéstralos
 * en la terminal, cada uno en una línea distinta.
 *   Pista: el carácter especial \n dentro de un texto hace un salto de línea.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ11 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        // Pedimos los 4 números uno a uno
        System.out.print("Escribe el primer número: ");
        int n1 = sc.nextInt();

        System.out.print("Escribe el segundo número: ");
        int n2 = sc.nextInt();

        System.out.print("Escribe el tercer número: ");
        int n3 = sc.nextInt();

        System.out.print("Escribe el cuarto número: ");
        int n4 = sc.nextInt();

        // Un solo println: cada \n mete un salto de línea entre número y número
        System.out.println("Los números son:\n" + n1 + "\n" + n2 + "\n" + n3 + "\n" + n4);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}
