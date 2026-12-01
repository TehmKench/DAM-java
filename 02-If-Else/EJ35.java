/*
 * EJERCICIO 35 · Tres números: ¿iguales, diferentes o ninguno?
 * Enunciado: pedir tres números y decir si son todos iguales, todos
 * diferentes o ni una cosa ni la otra.
 */
import java.util.Scanner;

public class EJ35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdueix tres números: ");
        // Leemos los tres números de una sola vez.
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();

        if (a == b && b == c) {
            // Si a=b y b=c, los tres son iguales.
            System.out.println("Són tots iguals");
        } else if (a != b && b != c && a != c) {
            // Comparamos todas las parejas: ninguna se repite.
            System.out.println("Són tots diferents");
        } else {
            // Caso intermedio: dos iguales y uno distinto.
            System.out.println("Ni una cosa ni l'altra");

            // OJO: el close() solo se ejecuta en esta rama (el else).
            sc.close();
        }
    }
}
