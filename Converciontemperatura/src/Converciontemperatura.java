import java.util.Scanner;

public class Converciontemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("selecciona una opcion:");
        System.out.println("1. fahrenheit a celsius:");
        System.out.print("2.celsius a fahrenheit: ");

        int opcion = scanner.nextInt();

        if (opcion == 1) {
            System.out.print("celsius: ");
            double celsius = scanner.nextDouble();
            System.out.println((celsius * 9/5) + 32 + "°F");
        } else {
            System.out.print("fahrenheit: ");
            double f = scanner.nextDouble();
            System.out.println((f - 32) / 1.8 + "°C");
        }

        scanner.close();
    }
}
