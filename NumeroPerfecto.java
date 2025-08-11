import java.util.Scanner;

public class NumeroPerfecto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese un número para verificar si es perfecto: ");
        int numero = scanner.nextInt();
        
        if (numero <= 0) {
            System.out.println("Por favor, ingrese un número positivo mayor que 0.");
        } else {

            if (esPerfecto(numero)) {
                System.out.println(numero + " es un número perfecto.");
                mostrarDivisores(numero);
            } else {
                System.out.println(numero + " no es un número perfecto.");
                System.out.println("Suma de divisores propios: " + sumaDivisoresPropios(numero));
            }
        }
        
        scanner.close();
    }
    
    public static boolean esPerfecto(int n) {
        return sumaDivisoresPropios(n) == n;
    }
    
    public static int sumaDivisoresPropios(int n) {
        int suma = 0;
        
        for (int i = 1; i <= n/2; i++) {
            if (n % i == 0) {
                suma += i;
            }
        }
        
        return suma;
    }
    
    public static void mostrarDivisores(int n) {
        System.out.print("Sus divisores propios son: ");
        int suma = 0;
        
        for (int i = 1; i <= n/2; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                suma += i;
            }
        }
        
        System.out.println("\nSuma de divisores: " + suma + " = " + n);
    }
}
