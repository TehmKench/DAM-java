/*
 * EJERCICIO 12 · Número par con booleano
 * Enunciado: Pide un número entero y muestra true si es par (divisible entre 2,
 * sin resto) o false si es impar.
 *   Pista: el operador % devuelve el resto de una división. Si n % 2 == 0, es par.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ12 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        // Leemos un número entero
        System.out.print("Escribe un número: ");
        int numero = sc.nextInt();

        // Variable booleana: solo puede valer true o false
        boolean esPar;

        // Si el resto de dividir entre 2 es 0 → es par → true
        // Si no (resto 1) → es impar → false
        if (numero % 2 == 0) {
            esPar = true;
        } else {
            esPar = false;
        }

        // Mostramos el resultado: true (par) o false (impar)
        System.out.println(esPar);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}
