import java.util.Scanner;

/*
 * EJERCICIO 45 · Bucle do-while: calculadora con opción "sortir"
 * Enunciado: calculadora que pregunta qué operación quiere hacer el usuario
 * y se repite hasta que elija la opción "sortir".
 */
public class EJ45 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcio;

        do {
            // Menú de opciones
            System.out.println("\n1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Sortir");
            System.out.print("Tria una opció: ");
            opcio = sc.nextInt();

            // Si elige una operación (1 a 4) pedimos los dos números
            if (opcio >= 1 && opcio <= 4) {
                System.out.print("Primer número: ");
                double a = sc.nextDouble();
                System.out.print("Segon número: ");
                double b = sc.nextDouble();

                if (opcio == 1) {
                    System.out.println("Resultat: " + (a + b));
                } else if (opcio == 2) {
                    System.out.println("Resultat: " + (a - b));
                } else if (opcio == 3) {
                    System.out.println("Resultat: " + (a * b));
                } else {
                    // No se puede dividir entre 0
                    if (b == 0) {
                        System.out.println("No es pot dividir entre 0");
                    } else {
                        System.out.println("Resultat: " + (a / b));
                    }
                }
            } else if (opcio != 5) {
                System.out.println("Opció no vàlida");
            }
        } while (opcio != 5); // salimos solo con la opción 5 (sortir)

        System.out.println("Adéu!");

        sc.close();
    }
}
