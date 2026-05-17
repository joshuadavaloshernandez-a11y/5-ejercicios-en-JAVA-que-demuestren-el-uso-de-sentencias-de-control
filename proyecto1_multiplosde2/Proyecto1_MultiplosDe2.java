package proyecto1_multiplosde2;

/**
 *
 * @author 
 * Proyecto: Imprimir en consola todos los números múltiplos de 2. 
 * El ciclo finalizará cuando el último múltiplo sea menor a 4570.
 */
public class Proyecto1_MultiplosDe2 {
    public static void main(String[] args) {
        
        System.out.println("=== MÚLTIPLOS DE 2 MENORES A 4570 ===\n");
        
        int numero = 2;
        
        while (numero < 4570) {
            System.out.println("Múltiplo: " + numero);
            numero += 2;
        }
        
        System.out.println("\n Último múltiplo: " + (numero - 2));
        System.out.println(" Se generaron " + ((numero - 2) / 2) + " múltiplos");
    }
}
        // TODO code application logic here