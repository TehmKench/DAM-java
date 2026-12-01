/*
 * EJERCICIO 33 · Validar un código de billete de avión
 * Enunciado: el código tiene 6 dígitos; el último es un dígito de control
 * que debe coincidir con el resto de dividir entre 7 los cinco primeros.
 */
import java.util.Scanner;

public class EJ33 {
    public static void main(String[] args) {

        Scanner llegir = new Scanner(System.in);
        System.out.println("Dona el teu codi del bitllet d'avió i et dirà si es vàlid o invàlid");
        int codi = llegir.nextInt();

        // Quitamos el último dígito (división entera entre 10): quedan los 5 primeros.
        double primeraPartRaw = codi/10;
        int primeraPart = (int)Math.floor(primeraPartRaw);
        // Último dígito = código menos los 5 primeros multiplicados por 10.
        int ultimNum = (codi-primeraPart*10);

        // Dígito de control esperado: resto de dividir los 5 primeros entre 7.
        int residu = primeraPart%7;

        System.out.printf("Codi: %d\nPrimers cinc digits: %d\nUltim numero: %d\nResidu: %d\n",codi,primeraPart,ultimNum,residu);

        // OJO: el ';' al final de este if lo deja vacío, así que la comprobación
        // de que el código tenga 6 cifras no afecta al bloque de debajo.
        if (codi > 99999 && codi < 1000000);
            // El código es válido si el último dígito coincide con el residuo.
            if (ultimNum == residu){
                System.out.println("Codi vàlid");
            } else {
                System.out.println("Codi invàlid");
            }
        llegir.close();
    }
}
