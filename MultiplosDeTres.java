import java.util.Scanner;

public class MultiplosDeTres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese un número N: ");
        int n = scanner.nextInt();
        
        if (n <= 0) {
            System.out.println("Por favor, ingrese un número positivo mayor que 0.");
        } else {
            System.out.println("Los múltiplos de 3 desde 1 hasta " + n + " son:");
            for (int i = 3; i <= n; i += 3) {
                System.out.print(i + " ");
            }
            System.out.println(); 
        }
        
        scanner.close();
    }
}

