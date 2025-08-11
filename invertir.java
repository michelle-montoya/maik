import java.util.Scanner;

public class invertir {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa un número: ");
        int numero = scanner.nextInt();
        String numeroStr = String.valueOf(Math.abs(numero)); // Math.abs para manejar negativos
        StringBuilder sb = new StringBuilder(numeroStr);
        String numeroReverso = sb.reverse().toString();
        int resultado = Integer.parseInt(numeroReverso);
        if (numero < 0) {
            resultado = -resultado;
        }
        
        System.out.println("Número original: " + numero);
        System.out.println("Número al revés: " + resultado);
        
        System.out.println("\n--- Método alternativo usando recursión ---");
        int resultadoRecursivo = numeroReverso (Math.abs(numero), 0);
        if (numero < 0) {
            resultadoRecursivo = -resultadoRecursivo;
        }
        
        System.out.println("Número al revés (recursión): " + resultadoRecursivo);
        
        scanner.close();
    }
}