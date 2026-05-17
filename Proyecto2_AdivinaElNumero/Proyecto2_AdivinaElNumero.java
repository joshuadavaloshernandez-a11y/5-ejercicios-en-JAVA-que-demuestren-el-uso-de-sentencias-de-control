package Proyecto2_AdivinaElNumero;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author
 * Proyecto: Crea una aplicación que permita adivinar un número. 
 * La aplicación genera un número aleatorio del 1 al 100. 
 * A continuación, va pidiendo números y va respondiendo si el número a adivinar es mayor o menor que el introducido, además de los intentos que te quedan 
 * (tienes 10 intentos para acertarlo).  El programa termina cuando se acierta el número (además te dice en cuantos intentos lo has acertado),
 * si se llega al limite de intentos te muestra el número que había generado.
 */
public class Proyecto2_AdivinaElNumero {
     public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int numeroSecreto = random.nextInt(100) + 1; 
        int intentos = 0;
        int intentosMaximos = 10;
        boolean acertado = false;
        
        System.out.println("=== JUEGO: ADIVINA EL NÚMERO ===\n");
        System.out.println("He generado un número secreto entre 1 y 100.");
        System.out.println("Tienes " + intentosMaximos + " intentos para adivinarlo.\n");
        
        while (intentos < intentosMaximos && !acertado) {
            System.out.print("Intento #" + (intentos + 1) + " - Ingresa un número: ");
            int numeroUsuario = scanner.nextInt();
            intentos++;
            int intentosRestantes = intentosMaximos - intentos;
            
            if (numeroUsuario == numeroSecreto) {
                acertado = true;
                System.out.println("\n🎉 ¡FELICIDADES! Adivinaste el número en " + intentos + " intentos.");
            } 
            else if (numeroUsuario < numeroSecreto) {
                System.out.println("El número secreto es MAYOR. Te quedan " + intentosRestantes + " intentos.\n");
            } 
            else {
                System.out.println("El número secreto es MENOR. Te quedan " + intentosRestantes + " intentos.\n");
            }
        }
        
        if (!acertado) {
            System.out.println("\n ¡AGOTASTE TUS INTENTOS!");
            System.out.println("El número secreto era: " + numeroSecreto);
        }
        
        scanner.close();
     }
    
}
