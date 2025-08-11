import java.util.Scanner;

public class ParesImpares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

        int contadorPares = 0;
        int contadorImpares = 0;
        
        System.out.println("Ingrese 10 números enteros:");
        
        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            int numero = scanner.nextInt();
            
    
            if (numero % 2 == 0) {
                contadorPares++;
            } else {
                contadorImpares++;
            }
        }
        

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Números pares: " + contadorPares);
        System.out.println("Números impares: " + contadorImpares);
        System.out.println("Total de números ingresados: " + (contadorPares + contadorImpares));
        
        double porcentajePares = (contadorPares * 100.0) / 10;
        double porcentajeImpares = (contadorImpares * 100.0) / 10;
        
        System.out.println("\nPorcentajes:");
        System.out.println("Pares: " + porcentajePares + "%");
        System.out.println("Impares: " + porcentajeImpares + "%");
        
        scanner.close();
    }
}
