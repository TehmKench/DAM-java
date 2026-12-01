/*
 * EJERCICIO 6 · Segundos del día
 * Enunciado: Escribe un programa que guarde una hora del día en tres
 * variables enteras (hora, minut y segons) y, a partir de ellas, calcule
 * y muestre:
 *   1. Los segundos que han pasado desde medianoche (00:00:00).
 *   2. Los segundos que faltan para el final del día (24:00:00).
 *   3. El porcentaje del día que ha transcurrido, con 2 decimales.
 * Toda la salida debe hacerse con System.out.printf.
 *
 * Ejemplo de salida (hora 9:25:30):
 *   Hora actual: 9:25:30
 *       > Segons des de mitjanit: 33930
 *       > Segons fins a final del dia: 52470
 *   Ha passat el 39.27% del dia.
 *
 * Pistas: 1 hora = 3600 s, 1 minuto = 60 s, 1 día = 86400 s.
 * Conceptos: int, operaciones aritméticas, división entera (/) y resto (%),
 *            printf con %d, %% y %n.
 */

public class EJ6 {

    public static void main(String[] args) {

        int hora, minut, segons, segonsMitjanit, segonsFinal, percentatge;

        hora = 9;
        minut = 25;
        segons = 30;

        // Cada hora son 3600 segundos y cada minuto 60.
        segonsMitjanit = hora * 3600 + minut * 60 + segons;

        // Un día tiene 86400 segundos (24 · 60 · 60).
        segonsFinal = 86400 - segonsMitjanit;

        // Multiplicamos por 10000 (en vez de por 100) para no perder los 2 decimales:
        // 33930 * 10000 / 86400 = 3927  ->  significa 39.27
        percentatge = segonsMitjanit * 10000 / 86400;

        // %d escribe un entero, %% escribe el símbolo % y %n salta de línea.
        System.out.printf("Hora actual: %d:%d:%d%n", hora, minut, segons);
        System.out.printf("    > Segons des de mitjanit: %d%n", segonsMitjanit);
        System.out.printf("    > Segons fins a final del dia: %d%n", segonsFinal);
        // percentatge / 100 -> parte entera (39)
        // percentatge % 100 -> los 2 decimales (27)
        System.out.printf("Ha passat el %d.%d%% del dia.%n", percentatge / 100, percentatge % 100);
    }
}
