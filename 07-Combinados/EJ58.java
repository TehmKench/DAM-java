import java.util.Scanner;

public class EJ58 {
    public static void main(String[] args) {
    /* EXERCICI 1:
    fes un programa que et demani una adreca IP i digui de quina clase es.
    Demana una ip en format decimal (Ex: 192.164.0.4) cada numero per separat.
    Cal comprovar la ip te el format correcte (4 numeros de 0 a 255).
    Si l'usuari escriu malament la ip o no te el format correcte , que segueixi demanant-la fins que introdueixi una ip correcta.
    Seguidament, que escrigui correctament la ip separada per punts i digui se l'adreca es de classe A, B, C, D o E.*/
       
    Scanner sc = new Scanner(System.in);
       
        int a, b, c, d;

        do {
            System.out.println("Introduce la IP (4 numeros de 0 a 255):");
            System.out.print(">  ");
            a = sc.nextInt();
            System.out.print(">  ");
            b = sc.nextInt();
            System.out.print(">  ");
            c = sc.nextInt();
            System.out.print(">  ");
            d = sc.nextInt();

            if (a < 0 || a > 255 || b < 0 || b > 255 || c < 0 || c > 255 || d < 0 || d > 255) {
                System.out.println("IP incorrecta, vuelve a introducirla.");
            }
        } while (a < 0 || a > 255 || b < 0 || b > 255 || c < 0 || c > 255 || d < 0 || d > 255);

        System.out.println("IP: " + a + "." + b + "." + c + "." + d);

        if (a <= 127) {
            System.out.println("Clase A");
        } else if (a <= 191) {
            System.out.println("Clase B");
        } else if (a <= 223) {
            System.out.println("Clase C");
        } else if (a <= 239) {
            System.out.println("Clase D");
        } else {
            System.out.println("Clase E");
        }

        sc.close();
    }
}
