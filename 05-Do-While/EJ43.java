import java.util.Scanner;

/*
 * EJERCICIO 43 · Bucle do-while: sumar números hasta que se escriba 0
 * Enunciado: pedir números al usuario y sumarlos hasta que escriba el 0.
 * Al final mostrar el resultado.
 */
public class EJ43 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int suma = 0;  // la suma empieza en 0
        int num;       // número que escribe el usuario

        do {
            System.out.print("Escriu un número (0 per acabar): ");
            num = sc.nextInt();
            suma = suma + num; // si es 0 no cambia la suma, así que no hace falta un if
        } while (num != 0);    // repetimos mientras no escriba 0

        System.out.println("La suma és: " + suma);

        sc.close();
    }
}
