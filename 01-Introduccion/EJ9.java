/*
 * EJERCICIO 9 · Mensaje de bienvenida
 * Enunciado: Pide al usuario su nombre, su edad y su altura por teclado
 * y muestra un mensaje de bienvenida personalizado con esos datos.
 *   Pista: usa la clase Scanner para leer lo que escribe el usuario.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ9 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        // print (sin ln) deja el cursor en la misma línea para escribir al lado
        System.out.print("¿Cómo te llamas? ");
        String nombre = sc.nextLine();     // nextLine() lee la línea entera como texto

        System.out.print("¿Cuántos años tienes? ");
        int edad = sc.nextInt();           // nextInt() lee un número entero

        // Ojo: el decimal se escribe con punto (1.75); con coma da error
        System.out.print("¿Cuánto mides (en metros, ej: 1.75)? ");
        float altura = sc.nextFloat();   // nextFloat() lee un número con decimales

        // Mostrar el mensaje concatenando texto y variables con +
        System.out.println("¡Bienvenido, " + nombre + "! Tienes " + edad + " años y mides " + altura + " m.");

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}
