/*
 * EJERCICIO 27 · Inicio de sesión
 * Enunciado: Guarda en el programa un usuario y una contraseña. Pide al
 * usuario que escriba su usuario y su contraseña y, con un if/else, muestra
 * "Acceso concedido" si las dos son correctas o "Acceso denegado" si no.
 */
import java.util.Scanner;

public class EJ27 {
    public static void main(String[] args) {
        // Credenciales guardadas en el programa.
        String usuarioGuardado = "admin";
        String contrasenaGuardada = "dam1234";

        Scanner sc = new Scanner(System.in);

        // Pedimos el usuario y la contraseña.
        System.out.print("Usuario: ");
        String usuario = sc.nextLine();
        System.out.print("Contraseña: ");
        String contrasena = sc.nextLine();

        if (usuario.equals(usuarioGuardado) && contrasena.equals(contrasenaGuardada)) {
            System.out.println("Acceso concedido. Bienvenido, " + usuario + ".");
        } else {
            System.out.println("Acceso denegado. Usuario o contraseña incorrectos.");
        }

        // Cerramos el Scanner para liberar el recurso.
        sc.close();
    }
}
