/*
 * EJERCICIO 26 · Saludo según la hora
 * Enunciado: pedir una hora (0-23) y mostrar "Buenos días", "Buenas tardes"
 * o "Buenas noches" según el tramo del día.
 */
import java.util.Scanner;

public class EJ26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pedimos la hora al usuario.
        System.out.print("Ingresa la hora (0-23): ");
        int hora = scanner.nextInt();

        // Aquí guardamos el mensaje que se mostrará al final.
        String saludo;

        if (hora < 0 || hora > 23) {
            // Fuera de rango: la hora no existe.
            saludo = "Hora no válida. Debe ser entre 0 y 23.";
        } else if (hora >= 6 && hora < 12) {
            // De 6:00 a 11:59.
            saludo = "¡Buenos días!";
        } else if (hora >= 12 && hora < 20) {
            // De 12:00 a 19:59.
            saludo = "¡Buenas tardes!";
        } else {
            // De 20:00 a 5:59.
            saludo = "¡Buenas noches!";
        }

        System.out.println(saludo);

        // Cerramos el Scanner para liberar el recurso.
        scanner.close();
    }
}
