import java.util.Scanner;

public class contar {
public static void main(String[]args){
    Scanner scan=new Scanner(System.in);
    System.out.print("Ingrese un número: ");
    int numero = scan.nextInt();
    String numeroTexto = String.valueOf(numero);
    if (numero < 0) {
        int digitos = numeroTexto.length() - 1;
            System.out.println("El número " + numero + " tiene " + digitos + " dígitos.");
    }
    else {
        int digitos = numeroTexto.length();
            System.out.println("El número " + numero + " tiene " + digitos + " dígitos.");
        }
        scan.close();
}

}
