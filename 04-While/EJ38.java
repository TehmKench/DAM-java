import java.util.Scanner;

/*
 * Enunciado: Pide un número N al usuario y muestra por pantalla
 * los números del 1 hasta N (ambos incluidos) usando un bucle while.
 */
public class EJ38 {
    public static void main(String[] args) {
        // Scanner para leer datos por teclado
        Scanner sc = new Scanner(System.in);

        // Pedimos el límite N al usuario
        System.out.print("Escriu un número: ");
        int n = sc.nextInt();

        // Contador: empieza en 1 y es la variable que controla el bucle
        int i = 1;

        // Mientras el contador no supere N, seguimos repitiendo
        while (i <= n) {
            System.out.println(i); // Mostramos el valor actual
            i++;                   // Incrementamos; sin esto el bucle sería infinito
        }

        // Cerramos el Scanner una sola vez, fuera del bucle
        sc.close();
    }
}
