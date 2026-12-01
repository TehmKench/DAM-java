/*
 * EJERCICIO 7 · ¿Pasa de curso?
 * Enunciado: Guarda el nombre de un alumno y sus 3 notas, calcula la media
 * y muestra si pasa de curso usando los tres operadores lógicos:
 *   && (AND), || (OR) y ! (NOT).
 */

public class EJ7 {

    public static void main(String[] args) {

       // Datos de partida: nombre y 3 notas (float para admitir decimales)
       String nombre = "Ana";
       float m01 = 6, m02 = 7, m03 = 5;
       float media;
       // boolean: variables que solo pueden valer true o false
       boolean notaBaja, pasa, suspende;

       // Media de las tres notas (suma entre paréntesis y luego / 3)
       media = (m01 + m02 + m03) / 3;

       notaBaja = m01 < 4 || m02 < 4 || m03 < 4;   // OR:  alguna nota por debajo de 4
       pasa     = media >= 5 && !notaBaja;         // AND + NOT: media aprobada y ninguna nota baja
       suspende = !pasa;                           // NOT: lo contrario de pasar

       // Mostrar resultados: texto + variable concatenados con +
       System.out.println("Alumno: " + nombre);
       System.out.println("Tu media es: " + media);
       System.out.println("¿Tiene alguna nota menor de 4? (OR)  " + notaBaja);
       System.out.println("¿Pasa de curso?            (AND) " + pasa);
       System.out.println("¿Suspende el curso?        (NOT) " + suspende);
    }
}
