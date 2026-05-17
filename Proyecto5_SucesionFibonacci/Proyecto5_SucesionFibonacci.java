package Proyecto5_SucesionFibonacci;

/** 
 *
 * @author 
 * Proyecto: Escribe un proyecto en Java que imprima los 50 primeros 
 * números de la sucesión de Fibonacci empezando en 0.
 */
public class Proyecto5_SucesionFibonacci {
     public static void main(String[] args) {
         System.out.println("=== SUCESIÓN DE FIBONACCI (50 PRIMEROS NÚMEROS) ===\n");
        
        long a = 0;  
        long b = 1; 
        long c;
        
        System.out.print(" Serie Fibonacci: " + a + ", " + b);
        
        for (int i = 3; i <= 50; i++) {
            c = a + b;
            System.out.print(", " + c);
            a = b;
            b = c;
        }
        
        System.out.println("\n\n Se generaron los primeros 50 números de Fibonacci");
     }
    
}
