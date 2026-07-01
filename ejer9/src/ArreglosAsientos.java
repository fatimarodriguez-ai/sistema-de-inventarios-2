import java.util.Scanner;
public class ArreglosAsientos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Invitados: ");
        int n = scanner.nextInt();
        System.out.print("Sillas: ");
        int k = scanner.nextInt();
        // Solo si hay suficientes invitados
        if (n >= k) {
            long resultado = 1;

            // Multiplica: n, n-1, n-2... hasta k números
            for (int i = 0; i < k; i++) {
                resultado = resultado * (n - i);
            }
            System.out.println("Arreglos posibles: " + resultado);
        } else {
            System.out.println("Error: Faltan invitados");
        }

        scanner.close();
    }
}