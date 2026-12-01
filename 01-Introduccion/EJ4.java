/*
 * EJERCICIO 4 · Celsius a Fahrenheit
 * Enunciado: Escribe un programa que pida una temperatura en grados Celsius
 * y la muestre convertida a grados Fahrenheit.
 *   - Fórmula: F = (C · 9 / 5) + 32
 *   - Ejemplo: 25 °C -> 77.0 °F
 * Conceptos: float, operadores aritméticos, concatenar texto y números.
 */

public class EJ4 {
   public static void main(String[] args) {

    // Float (con mayúscula) es la "clase envoltorio" de float. Aquí funciona igual
    // que float; uso decimales porque la conversión puede dar números con coma.
    Float temperatura, fahrenheit;

    // Pido la temperatura en Celsius. print no salta de línea.
    System.out.print("Introduce la temperatura en grados Celsius: ");
    // readLine() lee el texto tecleado y Float.parseFloat() lo convierte a número.
    temperatura = Float.parseFloat(System.console().readLine());

    // Conversión: F = (C * 9 / 5) + 32
    // Como temperatura es decimal, 9 / 5 da 1.8 (si todo fuera int daría 1).
    fahrenheit = (temperatura * 9 / 5) + 32;

    // Muestro el resultado entre dos líneas separadoras.
    // El + concatena (une) los textos con los valores de las variables.
    System.out.println("--------------------------------------");
    System.out.println("La temperatura en grados Celsius es: " + temperatura + "°C" + " y en grados Fahrenheit es: " + fahrenheit + "°F");
    System.out.println("--------------------------------------");
   }
}
