/*
 * EJERCICIO 8 · ¿Chocolates o chiles?
 * Enunciado: Dada una cantidad de dinero, calcula cuántos chocolates o
 * cuántos chiles puedes comprar y cuánto dinero te sobra en cada caso.
 *   Pista: usa la división entera (/) para las unidades y el resto (%) para el cambio.
 */
public class EJ8 {

    public static void main(String[] args) {

       // Datos de partida (en euros, números enteros)
       int dinero = 120;            // dinero disponible
       int precioChocolate = 3;    // precio de un chocolate
       int precioChile = 2;        // precio de un chile

       // Variables para guardar los resultados
       int chocolates, chiles, sobraChocolates, sobraChiles;

       // Chocolates: la división entera (/) da las unidades que caben
       // y el resto (%) el dinero que sobra. 24 / 3 = 8, 24 % 3 = 0
       chocolates = dinero / precioChocolate;
       sobraChocolates = dinero % precioChocolate;

       // Chiles: mismo cálculo con su precio. 24 / 2 = 12, 24 % 2 = 0
       chiles = dinero / precioChile;
       sobraChiles = dinero % precioChile;

       // Mostrar resultados concatenando texto y variables con +
       System.out.println("Tienes " + dinero + " euros.");
       System.out.println("Puedes comprar " + chocolates + " chocolates (" + precioChocolate + " € cada uno) y te sobran " + sobraChocolates + " €.");
       System.out.println("Puedes comprar " + chiles + " chiles (" + precioChile + " € cada uno) y te sobran " + sobraChiles + " €.");
    }
}


