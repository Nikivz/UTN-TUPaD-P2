package trabajo.practico.pkg1;

import java.util.Scanner;

/**
 *
 * @author Nicolas
 */
public class PruebaDivision {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- a. División de dos números enteros ---
        System.out.println("--- Parte A: División de Enteros (int) ---");
        System.out.print("Ingresa el primer número entero (dividendo): ");
        int dividendoInt = scanner.nextInt();

        System.out.print("Ingresa el segundo número entero (divisor): ");
        int divisorInt = scanner.nextInt();

        int resultadoInt = dividendoInt / divisorInt;

        System.out.println("Resultado de la división entera (" + dividendoInt + " / " + divisorInt + "): " + resultadoInt);
        System.out.println("----------------------------------------------\n"); 
        
        // --- b. Modificación para usar double ---
        System.out.println("--- Parte B: División con Decimales (double) ---");
        System.out.print("Ahora, ingresa el primer número (puede tener decimales): ");
        double dividendoDouble = scanner.nextDouble();

        System.out.print("Ingresa el segundo número (puede tener decimales): ");
        double divisorDouble = scanner.nextDouble();

        double resultadoDouble = dividendoDouble / divisorDouble;
        
        System.out.println("Resultado de la división double (" + dividendoDouble + " / " + divisorDouble + "): " + resultadoDouble);
        
        scanner.close();
    }
}
