/*
 * EJERCICIO 22 · Esfera
 * Enunciado: Haz un programa que pida el radio de una esfera
 * y calcule su área y su volumen.
 *   Pista: área = 4 · π · r²   ·   volumen = 4/3 · π · r³
 */
import java.util.Scanner; // Scanner no viene por defecto: hay que importarlo

public class EJ22 {
    public static void main(String[] args) {
        // Scanner lee lo que el usuario teclea (System.in = entrada estándar)
        Scanner sc = new Scanner(System.in);

        System.out.println("=== ESFERA ===");

        // double porque el radio puede tener decimales (usa punto: 2.5)
        System.out.print("Introduce el radio de la esfera: ");
        double radio = sc.nextDouble();

        // Math.PI es la constante π; las potencias se hacen multiplicando
        double area = 4 * Math.PI * radio * radio;
        // Ojo: 4.0 / 3 y no 4 / 3, porque con enteros 4 / 3 da 1 (se pierde el decimal)
        double volumen = 4.0 / 3 * Math.PI * radio * radio * radio;

        // Mostrar resultados concatenando texto y variables con +
        System.out.println("Área: " + area);
        System.out.println("Volumen: " + volumen);

        // Cerramos el Scanner para liberar el recurso
        sc.close();
    }
}

