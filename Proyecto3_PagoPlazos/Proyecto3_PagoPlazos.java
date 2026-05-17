package Proyecto3_PagoPlazos;

import java.util.Scanner;

/**
 *
 * @author 
 * Proyecto:  Una persona adquirió un producto para pagar en N meses. 
 * El primer mes pagará $100.00, el segundo $200.00, el tercero $400.00 y así sucesivamente. 
 * Realizar un programa para determinar cuánto debe pagar mensualmente y el total de lo que pagará después de los N meses.
 * Este programa puede servir para calcular otras compras y con diferentes plazos
 */
public class Proyecto3_PagoPlazos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CÁLCULO DE PAGO A PLAZOS ===\n");
        System.out.print("Ingrese el número de meses (N): ");
        int n = scanner.nextInt();
        
        float pagoMensual = 100;  
        float totalPagado = 0;
        
        System.out.println("\n--- DETALLE DE PAGOS MENSUALES ---\n");
        
        for (int mes = 1; mes <= n; mes++) {
            System.out.println("Mes " + mes + " → Pagar: $" + String.format("%.2f", pagoMensual));
            totalPagado += pagoMensual;
            pagoMensual *= 2;  
        }
        
        System.out.println("\n--- RESUMEN ---");
        System.out.println("Plazo: " + n + " meses");
        System.out.println("Total a pagar: $" + String.format("%.2f", totalPagado));
        
        scanner.close();
    }
    
}
