import java.util.Scanner;

/*
 * EJERCICIO 44 · Bucle do-while: adivinar un número
 * Enunciado: generar un número aleatorio entre 1 y 10 y pedir la solución
 * al usuario hasta que acierte.
 */
public class EJ44 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Math.random() da un decimal de 0 a 1 (sin llegar a 1); x10 y a int -> 0..9; +1 -> 1..10
        int secret = (int) (Math.random() * 10) + 1;
        int intent;

        do {
            System.out.print("Endevina el número (1-10): ");
            intent = sc.nextInt();
        } while (intent != secret); // repetimos hasta que acierte

        System.out.println("Has encertat! Era el " + secret);

        sc.close();
    }
}
