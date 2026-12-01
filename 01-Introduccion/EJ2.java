/*
 * EJERCICIO 2 · Rectángulo
 * Enunciado: Escribe un programa que pida la base y la altura de un
 * rectángulo y muestre la base, la altura, el perímetro y el área.
 *   - Perímetro: P = 2 · (base + altura)
 *   - Área:      A = base · altura
 * Conceptos: leer varios datos, prioridad de operadores con paréntesis.
 */

import java.util.Scanner; // Scanner sirve para leer lo que escribe el usuario

public class EJ2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Creamos el Scanner que lee del teclado
        float base, altura, perimetro, area;

        // Pedimos la base. print no salta de línea, así se escribe al lado de la pregunta.
        System.out.print("Introduce la base del rectángulo: ");
        // nextFloat() lee un número decimal (OJO: según el idioma del sistema puede pedir coma: 2,5).
        base = sc.nextFloat();

        // Pedimos la altura de la misma forma.
        System.out.print("Introduce la altura del rectángulo: ");
        altura = sc.nextFloat();

        // P = 2 · (base + altura)
        // Los paréntesis hacen que primero se sume y después se multiplique.
        perimetro = 2 * (base + altura);

        // Área: base por altura
        // A = base · altura
        area = base * altura;

        // Mostramos los resultados. El + concatena el texto con el valor de la variable.
        System.out.println("La base es: " + base);
        System.out.println("La altura es: " + altura);
        System.out.println("El perímetro es: " + perimetro);
        System.out.println("El área es: " + area);

        sc.close(); // Cerramos el Scanner al terminar
    }
}

