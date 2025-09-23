package trabajo.practico.pkg1;

import java.util.Scanner;

/**
 *
 * @author Nicolas
 */
public class CalculadoraBasica {

    public static void main(String[] args) {
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("--- Calculadora (variable renombrada a 'lector') ---");
        
        System.out.print("Ingresa el primer número entero: ");
        int numero1 = lector.nextInt(); // Usamos 'lector'
        
        System.out.print("Ingresa el segundo número entero: ");
        int numero2 = lector.nextInt(); // Usamos 'lector'
        
        int suma = numero1 + numero2;
        int resta = numero1 - numero2;
        int multiplicacion = numero1 * numero2;
        
        double division = (double) numero1 / numero2;
        
        System.out.println("\n--- Resultados ---");
        System.out.println("Suma: \t\t" + numero1 + " + " + numero2 + " = " + suma);
        System.out.println("Resta: \t\t" + numero1 + " - " + numero2 + " = " + resta);
        System.out.println("Multiplicación: " + numero1 + " * " + numero2 + " = " + multiplicacion);
        System.out.println("División: \t" + numero1 + " / " + numero2 + " = " + division);
        
        lector.close();
    }
}