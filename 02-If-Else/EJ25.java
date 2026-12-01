/*
 * EJERCICIO 25 · Número capicúa
 * Endedeunciado: Pide un número y muestra true si es capicúa (se lee igual de
 * izquierda a derecha que de derecha a izquierda, por ejemplo 12321) o false
 * si no lo es. Hay que usar if/else y una variable booleana.
 *   Pista: compara la primera cifra con la última y la segunda con la penúltima.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ25 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        // Leemos el número como texto (String) para poder mirar cada cifra con charAt()
        // Suponemos un número de 5 cifras, como el ejemplo 12321
        System.out.print("Escribe un número de 5 cifras: ");
        String numero = sc.nextLine();

        // Variable booleana: solo puede valer true o false
        boolean esCapicua;

        // Si se cumplen las dos parejas (&&) → es capicúa → true
        // Si no → no es capicúa → false
        if (numero.charAt(0) == numero.charAt(4) && numero.charAt(1) == numero.charAt(3)) {
            esCapicua = true;
        } else {
            esCapicua = false;
        }

        // Mostramos el resultado: true (capicúa) o false (no capicúa)
        System.out.println(esCapicua);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}
