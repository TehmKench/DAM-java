/*
 * EJERCICIO 13 · Tienda de descuentos
 * Enunciado: Pide el nombre de un producto y su precio por teclado,
 * aplica un 15% de descuento y muestra el precio con descuento.
 *   - Fórmula: precioConDescuento = precio * 0.85
 * Conceptos: String, double, Scanner, System.console, operaciones.
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ13 {
    public static void main(String[] args) {
        // Creamos el Scanner que lee del teclado (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        // Variable de texto para el nombre del producto
        String nombre;

        System.out.println("Bienvenido a la tienda de descuentos");
        System.out.print("Introduzca el nombre del producto: ");
        nombre = System.console().readLine(); // readLine() lee lo que escribes hasta pulsar Enter

        // Pedimos el precio con decimales
        System.out.print("Escribe un precio del producto: ");
        double precio = sc.nextDouble(); // nextDouble() lee un número con decimales

        // Aplicamos el 15% de descuento: pagar el 85% del precio original
        double preciocondescuento = precio * 0.85;

        // Mostramos el resultado concatenando texto y variables con +
        System.out.println("El precio con descuento es: " + nombre + preciocondescuento);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}
