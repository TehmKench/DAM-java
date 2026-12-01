/*
 * EJERCICIO 3 · Fecha
 * Enunciado: Escribe un programa que pida el día de la semana, el día,
 * el mes y el año, y muestre la fecha completa con el formato:
 *   La fecha es: Lunes 29/9/2026
 * Conceptos: variables String, leer texto, concatenar con +.
 */

public class EJ3 {
    public static void main(String[] args) {
        // Variables de tipo String (texto) para guardar lo que escribe el usuario
        String diaSemana, dia, mes, año;

        // Pedimos el nombre del día (Lunes, Martes...)
        System.out.print("Introduce el día de la semana: ");
        diaSemana = System.console().readLine(); // readLine() lee lo que escribes hasta pulsar Enter

        // Pedimos el número del día (1-31)
        System.out.print("Introduce el día (número): ");
        dia = System.console().readLine();

        // Pedimos el mes
        System.out.print("Introduce el mes: ");
        mes = System.console().readLine();

        // Pedimos el año
        System.out.print("Introduce el año: ");
        año = System.console().readLine();

        // Mostramos el resultado. El + une (concatena) los textos:
        // " " pone un espacio y "/" separa día, mes y año
        System.out.println("--------------------------------------");
        System.out.println("La fecha es: " + diaSemana + " " + dia +  "/" + mes + "/" + año);
        System.out.println("--------------------------------------");
    }
}
