import java.util.Scanner;

public class EJ60 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una palabra: ");
        String palabra = sc.nextLine();

        String cifrada = "";

        // Recorremos la palabra letra a letra
        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);

            // Sumamos 3 a la letra: a -> d, h -> k...
            letra = (char) (letra + 3);

            // Si nos pasamos de la z, volvemos al principio: x -> a, y -> b, z -> c
            if (letra > 'z') {
                letra = (char) (letra - 26);
            }

            cifrada = cifrada + letra;
        }

        System.out.println("Palabra encriptada: " + cifrada);

        sc.close();
    }
    /*EXERCICI 3 : Encriptacio
    El xifratge de Cesar encripta les lletres amb un desplacament de 3 posicions a l'abecedari de manera que si la paraula fos
    hola xifrada pasaria tal que krod con la taula.
    Demana una paraula a l'usuari.
    Recorre cadascuna de les lletres de la paraula i fes el desplacament pertinent de cada lletra per la nova lletra.
    Mostra les noves lletras encriptades
    */


}
