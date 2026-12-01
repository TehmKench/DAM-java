import java.util.Scanner;

/*
 * EJERCICIO 50 · Bucle for: tabla de multiplicar
 * Enunciado: Fes un programa que demani un número i mostri la seva taula
 * de multiplicar de l'1 al 10.
 */
public class EJ50 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Escriu un número: ");
        int n = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        sc.close();
    }
}
