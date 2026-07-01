import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        do {
            System.out.print("Ingrese un número (0 para salir): ");
            numero = scanner.nextInt();
            if (numero != 0) {
                long factorial = 1;

                for (int i = 1; i <= numero; i++) {
                    factorial = factorial * i;
                }

                System.out.println(numero + "! = " + factorial);
                System.out.println();
            }
        } while (numero != 0);
        System.out.println("¡Programa terminado!");
        scanner.close();
    }
}