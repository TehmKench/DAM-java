/*
 * EJERCICIO 37 · Números romanos del 50 al 60
 * Enunciado: pedir un número entre 50 y 60 y mostrarlo en números romanos
 * usando un switch.
 */
import java.util.Scanner;

public class EJ37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introdueix un nombre entre 50 i 60: ");
        int n = sc.nextInt();

        // Un case por cada número; el break evita que siga con el siguiente case.
        switch (n) {
            case 50: System.out.println("L");     break;
            case 51: System.out.println("LI");    break;
            case 52: System.out.println("LII");   break;
            case 53: System.out.println("LIII");  break;
            case 54: System.out.println("LIV");   break;
            case 55: System.out.println("LV");    break;
            case 56: System.out.println("LVI");   break;
            case 57: System.out.println("LVII");  break;
            case 58: System.out.println("LVIII"); break;
            case 59: System.out.println("LIX");   break;
            case 60: System.out.println("LX");    break;
            default:
                // Cualquier número fuera de 50-60.
                System.out.println("Error: el nombre ha d'estar entre 50 i 60");
                // OJO: el close() solo se ejecuta en el default.
                sc.close();
        }
    }
}
