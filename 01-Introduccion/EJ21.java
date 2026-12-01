/*
 * EJERCICIO 21 · Adivina el número
 * Enunciado: La máquina elige un número del 1 al 100, pide al usuario
 * un número por teclado y muestra si ha acertado (true/false).
 * Después revela el número que había elegido la máquina.
 * Conceptos: Math.random, casting a int, boolean, concatenar con +.
 */
import java.util.Scanner; 

public class EJ21 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);
        // * 100 -> entre 0.0 y 100.0, (int) quita los decimales -> 0 a 99.
        // + 1 -> lo pasamos al rango 1 a 100.
        int secreto = (int) (Math.random() * 100) + 1;

        // print (sin ln) deja el cursor en la misma línea para escribir al lado
        System.out.print("Adivina el numero (1-100): ");
        int intento = sc.nextInt(); // nextInt() lee un número entero

        // Variable booleana: solo puede valer true o false.
        // == compara si son iguales: true si acertó, false si no.
        boolean acertado = (intento == secreto);

        // Mostramos el resultado concatenando texto y variables con +
        System.out.println("Has acertado: " + acertado);
        System.out.println("El numero era: " + secreto);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}

