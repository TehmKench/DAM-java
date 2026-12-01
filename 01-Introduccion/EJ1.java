/*
 * EJERCICIO 1 · Círculo
 * Enunciado: Escribe un programa que pida al usuario el radio de un círculo
 * y muestre por pantalla el radio, el perímetro y el área.
 *   - Perímetro: P = 2 · π · r
 *   - Área:      A = π · r²
 * Conceptos: variables float, leer por teclado, Math.PI, casting (float).
 */

public class EJ1 {

 
    public static void main(String[] args) {

        float radio, perimetro, area;
        // print (sin "ln") escribe el texto SIN salto de línea,
        System.out.print("Introduce el radio del circulo: ");

        // System.console().readLine() lee lo que el usuario teclea como texto (String).
        // Float.parseFloat(...) convierte ese texto en un número float. Ej: "2.5" -> 2.5
        // Si el usuario escribe algo que no es un número, el programa falla (NumberFormatException).
        radio = Float.parseFloat(System.console().readLine());

        // Perímetro (longitud de la circunferencia): P = 2 · π · r
        perimetro = 2 * (float)Math.PI * radio;

        // Área del círculo: A = π · r²  (r² = radio * radio)
        area = (float)Math.PI * radio * radio;

        // println escribe el texto y SÍ salta de línea al final.
        // El operador + une (concatena) el texto con el valor de la variable.
        System.out.println("El radio es: " + radio);
        System.out.println("El perímetro es: " + perimetro);
        System.out.println("El área es: " + area);
    }
}

