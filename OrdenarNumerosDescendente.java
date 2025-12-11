import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class OrdenarNumerosDescendente {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        Integer[] numeros = new Integer[10];

        System.out.println("Por favor, ingrese 10 números:");

        
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            
            numeros[i] = scanner.nextInt();
        }

        
        scanner.close();

        
        
        
        Arrays.sort(numeros, Collections.reverseOrder());

        
        System.out.println("\nLos números ordenados de mayor a menor son:");
        for (Integer numero : numeros) {
            System.out.println(numero);
        }
    }
}
