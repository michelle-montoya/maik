import java.util.Scanner;

public class digitos {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);
        System.out.println("ingrese el numero que quiera: ");
        int n = leer.nextInt();
        int d = Integer.toString(n).length();
        int t = 0;
        if (d >= 2){
            for (int i = 0; i < d; i++) {
            String num = String.valueOf(Integer.toString(n).charAt(i));
            t+=Integer.parseInt(num);
        }
        System.out.println("La suma es: "+t);
        }else {
            System.out.println("ingrese un numero con más digitos");
        }
    }
}
