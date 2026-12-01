/*
 * EJERCICIO 23 · Hora del sistema
 * Enunciado: Haz un programa que muestre la hora actual del sistema.
 */
import java.time.LocalTime;                 // clase que representa una hora (sin fecha)
import java.time.format.DateTimeFormatter;  // permite elegir cómo se escribe la hora

public class EJ23 {
    public static void main(String[] args) {
        // LocalTime.now() lee la hora del sistema
        LocalTime ahora = LocalTime.now();

        // Formato HH:mm:ss -> HH horas (00-23), mm minutos, ss segundos.
        // Ej: 09:05:03. Sin formato saldría con milisegundos (09:05:03.123456)
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");

        // format(...) convierte la hora en texto con el patrón indicado
        System.out.println("Hora actual: " + ahora.format(formato));
    }
}
