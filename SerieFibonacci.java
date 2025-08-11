import java.util.Scanner;

public class SerieFibonacci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

        System.out.print("Ingrese cuántos términos de la serie Fibonacci desea ver: ");
        int n = scanner.nextInt();
        
     
        if (n <= 0) {
            System.out.println("Por favor, ingrese un número positivo mayor que 0.");
        } else {
            System.out.println("Los primeros " + n + " términos de la serie Fibonacci son:");
            mostrarFibonacci(n);
        }
        
        scanner.close();
    }
    
  
    public static void mostrarFibonacci(int n) {
   
        if (n >= 1) {
            System.out.print("0 ");
        }
        if (n >= 2) {
            System.out.print("1 ");
        }
        
    
        long anterior1 = 0;
        long anterior2 = 1; 
        
        for (int i = 3; i <= n; i++) {
            long siguiente = anterior1 + anterior2;
            System.out.print(siguiente + " ");
            
            anterior1 = anterior2;
            anterior2 = siguiente;
        }
        
        System.out.println(); 
    }
    
    public static void mostrarFibonacciConIndices(int n) {
        long anterior1 = 0;
        long anterior2 = 1;
        
        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.println("F(" + i + ") = 0");
            } else if (i == 2) {
                System.out.println("F(" + i + ") = 1");
            } else {
                long siguiente = anterior1 + anterior2;
                System.out.println("F(" + i + ") = " + siguiente);
                anterior1 = anterior2;
                anterior2 = siguiente;
            }
        }
    }
} 
    

