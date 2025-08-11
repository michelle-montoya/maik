import java.util.Scanner;

public class numero{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n,i = 1,c = 0;
        System.out.println("ingrese el numero que desee: ");
        n = scan.nextInt();
        while (i <= n){
            if(n % i == 0){
                c++;
            }
            i++;
        }
        if (c == 2){
            System.out.println("El numero" +n+ "es primo");
        }
        else{
            System.out.println("El numero" +n+ "noes primo");
        }
        scan.close();
    }
}