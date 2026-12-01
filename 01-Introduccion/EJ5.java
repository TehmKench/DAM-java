/*
 * EJERCICIO 5 · Ficha personal e IMC
 * Enunciado: Escribe un programa que pida nombre, apellido, género (H/M),
 * edad, altura en centímetros y peso en kilogramos. Calcula el Índice de
 * Masa Corporal y muestra toda la información en una sola línea:
 *   Informacion de Ana Pérez (M) 20 anys 60.0 kg 165.0 cm IMC = 22.03
 *   - Fórmula: IMC = peso / altura²   (¡altura en METROS!)
 * Conceptos: mezclar String y Float, pasar cm a m, operaciones con paréntesis.
 */

public class EJ5 {
   public static void main(String[] args) {
    // Datos de texto: no hacemos cuentas con ellos, solo los mostramos.
    // (La edad también la guardo como texto porque solo se imprime.)
    String nombre, apellido, genero, edad;
    // Datos numéricos con decimales: los necesitamos para calcular el IMC.
    Float altura, peso, imc, metros;

    // Leemos los datos de texto: readLine() devuelve directamente un String.
    System.out.print("Introduce tu nombre: ");
    nombre = System.console().readLine();

    System.out.print("Introduce tu apellido: ");
    apellido = System.console().readLine();

    System.out.print("Introduce tu genero (H/M): ");
    genero = System.console().readLine();

    System.out.print("Introduce tu edad: ");
    edad = System.console().readLine();

    // Leemos los datos numéricos: hay que convertir el texto a número con parseFloat.
    System.out.print("Introduce tu altura en centimetros: ");
    altura = Float.parseFloat(System.console().readLine());

    System.out.print("Introduce tu peso en kilogramos: ");
    peso = Float.parseFloat(System.console().readLine());

    // La fórmula del IMC usa metros, así que pasamos de cm a m: 175 cm -> 1.75 m
    metros = altura / 100;

    // IMC = peso / (altura en metros al cuadrado)
    // Los paréntesis obligan a calcular primero metros * metros y luego dividir.
    imc = peso / (metros * metros);

    // Mostramos todo en una línea concatenando textos y variables con +.
    System.out.println("----------------------------------------");
    System.out.println("Informacion de " + nombre + " " + apellido + " (" + genero + ") " + edad + " anys " + peso + " kg " + altura + " cm IMC = " + imc);
    System.out.println("----------------------------------------");
   }
}
