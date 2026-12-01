/*
 * EJERCICIO 46 · Bucle for: números pares hasta el 20
 * Enunciado: Fes un programa que mostri els números parells fins al 20.
 */
public class EJ46 {
    public static void main(String[] args) {
        // Empezamos en 2 y sumamos de 2 en 2, así solo salen los pares
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }
    }
}
