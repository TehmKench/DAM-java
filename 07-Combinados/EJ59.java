import java.util.Random;
import java.util.Scanner;

public class EJ59 {

    /* EXERCICI 2:
    Escriu un programa que jugui a pedra-paper-tisora:
    Dona la benvinguda al joc, i demana el nom del jugador/a
    El programa genera un numero aleatori internament 0, 1 o 2 representan las posibilitats de pedra paper i tisora.
    El programa demana un numero de 0, 1 o 2 pero jugar.
    Finalment mostra un missatge indicant si l'usuari o l'ordinador gana, pierda o empatan y menciona que mano ha escogido cada uno
    Todo esto al mejor de 3
    */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        String[] manos = {"Piedra", "Papel", "Tijera"};

        System.out.println("¡Bienvenido/a a Piedra, Papel o Tijera!");
        System.out.print("¿Cómo te llamas? ");
        String nombre = sc.nextLine();

        int puntosJugador = 0, puntosOrdenador = 0, ronda = 1;

        // Al mejor de 3: gana quien llegue antes a 2 victorias (los empates no cuentan)
        while (puntosJugador < 2 && puntosOrdenador < 2) {
            System.out.println("\n--- Ronda " + ronda + " ---");

            int jugador;
            do {
                System.out.print(nombre + ", elige (0 = Piedra, 1 = Papel, 2 = Tijera): ");
                jugador = sc.nextInt();
                if (jugador < 0 || jugador > 2) {
                    System.out.println("Número incorrecto, tiene que ser 0, 1 o 2.");
                }
            } while (jugador < 0 || jugador > 2);

            int ordenador = rnd.nextInt(3);

            System.out.println(nombre + " ha elegido " + manos[jugador] + ".");
            System.out.println("El ordenador ha elegido " + manos[ordenador] + ".");

            // Cada mano gana a la anterior: Papel > Piedra, Tijera > Papel, Piedra > Tijera
            if (jugador == ordenador) {
                System.out.println("¡Empate!");
            } else if ((jugador - ordenador + 3) % 3 == 1) {
                System.out.println("¡" + nombre + " gana la ronda!");
                puntosJugador++;
            } else {
                System.out.println("¡El ordenador gana la ronda!");
                puntosOrdenador++;
            }

            System.out.println("Marcador: " + nombre + " " + puntosJugador + " - " + puntosOrdenador + " Ordenador");
            ronda++;
        }

        if (puntosJugador == 2) {
            System.out.println("\n¡Enhorabuena " + nombre + ", has ganado la partida!");
        } else {
            System.out.println("\nHas perdido, " + nombre + ". El ordenador gana la partida.");
        }

        sc.close();
    }
}
