/*
 * EXAMEN · 6 ejercicios de repaso (entrada de datos, operaciones,
 * Math, String y booleanos).
 */
import java.util.Scanner; 

public class examen {
    public static void main(String[] args) {
            
    // Un único Scanner para leer todos los datos del examen.
    Scanner sc = new Scanner(System.in);

    System.out.println("--- Exercici 1 ---");

    // Ejercicio 1: precio del viaje = kg × 3 €.
    System.out.println("Introdueix les dades del teu viatge (origen, destí i pes en kg):");
    System.out.print("> ");

    String origen = sc.nextLine();
    System.out.print("> ");

    String desti = sc.nextLine();
    System.out.print("> ");

    double kgg = sc.nextDouble();

    // Precio: 3 € por cada kg.
    double preu = kgg * 3;

    System.out.println("El teu viatge de " + origen + " a " + desti + " té un preu de " + preu + "€." );
    
    System.out.println("--- Exercici 2 ---");

    // Ejercicio 2: conversión de kg a libras (1 kg = 2,20 lb).
    System.out.println("Benvinguda al conversor de pes, escriu una quantitat en kg per calcular quants lliures són:");
    System.out.print("> ");
    double kg = sc.nextDouble();

    // Multiplicamos por el factor de conversión.
    double lliures = kg * 2.20;
    System.out.println("El pes de > " + kg + " equival a " + lliures + " lb");

    System.out.println("--- Exercici 3 ---");
    // Ejercicio 3: total de dinero a partir de monedas de 10, 20 y 50 céntimos.
    System.out.println("Introdueix la quantitat de monedas de 10 centinms que tens:");
    System.out.print("> ");
    float m5 = sc.nextFloat();
    System.out.println("Ara introdueix la quantitat de 20 centimns que tens:");
    System.out.print("> ");
    float m20 = sc.nextFloat();
    System.out.println("Ara introdueix quantes monedas tens de 50 centims:");
    System.out.print("> ");
    float m50 = sc.nextFloat();

    // Cantidad de monedas × valor de cada moneda, todo sumado.
    double total = m5 * 0.10 + m20 * 0.20 + m50 * 0.50;
    System.out.println("En total tens " + total + " €.");

    System.out.println("--- Exercici 4 ---");
    // Ejercicio 4: coste total, redondeo, mayor y menor de cinco precios.
    System.out.println("Introdueix cinc nombres de un prodcte:");
    System.out.print("> ");
    double a = sc.nextDouble();
    System.out.print("> ");
    double b = sc.nextDouble();
    System.out.print("> ");
    double c = sc.nextDouble();
    System.out.print("> ");
    double d = sc.nextDouble();
    System.out.print("> ");
    double e = sc.nextDouble();

    // Suma de los cinco precios.
    double costetotal = a + b + c + d + e;
    // OJO: Math.max(c, d) + e suma e en vez de compararlo; para el mayor/menor
    // real habría que anidar los cinco: Math.max(Math.max(Math.max(a, b), Math.max(c, d)), e).
    double mesGran = Math.max(Math.max(a, b), Math.max(c, d) + e);
    double mesPetit = Math.min(Math.min(a, b), Math.min(c, d) + e);
    // Math.round redondea al entero más cercano.
    double redondeado = Math.round(costetotal);
    System.out.println("El coste de la compra es " + costetotal + ".");
    System.out.println("El coste de la compra es (Arrodoniment solidari) " + redondeado + ".");
    System.out.println("El número més gran és el " + mesGran + ".");
    System.out.println("El número més gran és el " + mesPetit + ".");

    System.out.println("--- Exercici 5 ---");
    // Ejercicio 5: ¿empieza y acaba con la misma letra (cap-i-cua)?
    System.out.println("Introdueix una paraula:");
    System.out.print("> ");
    String paraula = sc.next();
    // Comparamos la primera letra con la última (posición length() - 1).
    boolean capICua = paraula.charAt(0) == paraula.charAt(paraula.length() - 1 );
    System.out.println("La paraula és cap-i-cua? " + capICua);

    System.out.println("--- Exercici 6 ---");
    // Ejercicio 6: comprobar usuario y contraseña guardados en el programa.
    String usuariGuardat = "@annnnna";
    String contrasenyaGuardada = "4821";

    System.out.println("Escriu el teu nom d'usuari i la contrasenya:");
    System.out.print("> ");
    String usuari = sc.next();
    System.out.print("> ");
    String contrasenya = sc.next();

    // equals compara el texto; && exige que ambos coincidan.
    boolean coincideixen = usuari.equals(usuariGuardat) && contrasenya.equals(contrasenyaGuardada);
    System.out.println("Les credencials coincideixen? " + coincideixen);

        // Cerramos el Scanner al terminar.
        sc.close();
    }
}

