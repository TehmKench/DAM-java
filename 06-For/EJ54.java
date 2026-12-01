/*
 * EJERCICIO 54 · Contar notas de una clase (for)
 * Enunciado: Lee las notas de los alumnos de una clase y di cuántos están
 * suspendidos (menos de 5), aprobados (5 y 6), notables (7 y 8) y
 * excelentes (9 y 10).
 */

public class EJ54 {

    public static void main(String[] args) {

        int suspensos = 0;
        int aprobados = 0;
        int notables = 0;
        int excelentes = 0;

        // Preguntamos cuántos alumnos hay
        System.out.print("¿Cuántos alumnos? ");
        int alumnos = Integer.parseInt(System.console().readLine());

        // Pedimos una nota por cada alumno
        for (int i = 0; i < alumnos; i++) {
            System.out.print("Nota: ");
            int nota = Integer.parseInt(System.console().readLine());

            if (nota < 5) {
                suspensos++;
            } else if (nota < 7) {
                aprobados++;
            } else if (nota < 9) {
                notables++;
            } else {
                excelentes++;
            }
        }

        System.out.println("Suspensos: " + suspensos);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Notables: " + notables);
        System.out.println("Excelentes: " + excelentes);
    }
}
