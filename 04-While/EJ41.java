import java.util.Scanner;

/*
 * EJERCICIO 41 · Bucle while: factorial de un número
 * Enunciado: calcular el factorial de un número que se pide por teclado.
 */
public class EJ41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escriu un número: ");
        int n = sc.nextInt();

        int factorial = 1;
        int i = 1;          

        while (i <= n) {
            factorial = factorial * i;
            i++;
        }

        System.out.println(n + "! = " + factorial);

        sc.close();
    }
}
