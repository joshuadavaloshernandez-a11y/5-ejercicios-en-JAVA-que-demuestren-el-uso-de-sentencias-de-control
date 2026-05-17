package Proyecto4_MejorPromedio;

import java.util.Scanner;

/**
 *
 * @author 
 * Proyecto: Elaborar un programa que lea por cada alumno (Son 20 alumnos) de la materia de POO 
 * su número de control y su calificación en cada una de las 5 unidades de la materia. 
 * Al final que escriba el número de control del alumno que obtuvo mayor promedio.
 * Suponga que los alumnos tienen diferentes promedios. (Se resuelve con ciclos andidados)
 */
public class Proyecto4_MejorPromedio {
     public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);
        
        final int TOTAL_ALUMNOS = 20;
        final int TOTAL_UNIDADES = 5;
        float mejorPromedio = -1;
        String mejorAlumno = "";
        
        System.out.println("=== SISTEMA DE PROMEDIOS (20 ALUMNOS) ===\n");
        
        // Ciclo externo: para cada alumno
        for (int i = 1; i <= TOTAL_ALUMNOS; i++) {
            System.out.println("\n--- ALUMNO #" + i + " ---");
            System.out.print("Número de control: ");
            String numControl = scanner.next();
            
            float sumaCalificaciones = 0.0f;
            
            // Ciclo interno: para las 5 unidades
            for (int unidad = 1; unidad <= TOTAL_UNIDADES; unidad++) {
                float calificacion;
                do {
                    System.out.print("Calificación Unidad " + unidad + " (0-100): ");
                    calificacion = scanner.nextFloat();
                    
                    if (calificacion < 0 || calificacion > 100) {
                        System.out.println(" Error: La calificación debe estar entre 0 y 100");
                    }
                } while (calificacion < 0 || calificacion > 100);
                
                sumaCalificaciones += calificacion;
            }
            
            float promedio = sumaCalificaciones / TOTAL_UNIDADES;
            System.out.println(" Promedio del alumno: " + String.format("%.2f", promedio));
            
            // Verificar si este alumno tiene el mejor promedio
            if (promedio > mejorPromedio) {
                mejorPromedio = promedio;
                mejorAlumno = numControl;
            }
        }
        
        // Resultado final
        System.out.println("\n=== RESULTADO FINAL ===");
        System.out.println(" Alumno con mejor promedio: " + mejorAlumno);
        System.out.println(" Promedio: " + String.format("%.2f", mejorPromedio));
        
        scanner.close();
     }
}
