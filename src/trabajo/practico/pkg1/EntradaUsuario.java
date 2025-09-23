package trabajo.practico.pkg1;

import java.util.Scanner;

/**
 *
 * @author Nicolas
 */
public class EntradaUsuario {

    public static void main(String[] args) {
        
        Scanner lector = new Scanner(System.in);
        
        System.out.println("--- Formulario de Registro ---");
        
        System.out.print("Por favor, ingresa tu nombre: ");
        String nombre = lector.nextLine();
        
        System.out.print("Ahora, ingresa tu edad: ");
        int edad = lector.nextInt();
        
        System.out.println("\n--- Datos Ingresados ---");
        System.out.println("¡Hola, " + nombre + "!");
        System.out.println("Tu edad es: " + edad + " años.");
        
        lector.close();
    }
    
}