/*
 * EJERCICIO 24 · Notas con if / else if
 * Enunciado: según una nota, mostrar "Excelente", "Notable", "Aprobado"
 * o "Suspendido" encadenando condiciones.
 */
public class EJ24 {
    public static void main(String[] args) {

        // Nota que vamos a evaluar (se cambia a mano para probar).
        int nota = 10;

        // Las condiciones se comprueban en orden: la primera que se cumple
        // ejecuta su bloque y las demás se saltan.
        if (nota > 9) {
            System.out.println("Excelente");
        } else if (nota > 7) {
            System.out.println("Notable");
        } else if (nota > 5) {
            System.out.println("Aprovado");
        } else {
            // Si no se cumple ninguna anterior, la nota es de suspenso.
            System.out.println("Suspendido");
        }
    }
}
