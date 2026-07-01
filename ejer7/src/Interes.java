import java.util.Scanner;
public class Interes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Capital inicial: ");
        double capital = sc.nextDouble();

        System.out.print("Plazo en años: ");
        int años = sc.nextInt();

        System.out.print("Tasa de interés (%): ");
        double tasa = sc.nextDouble() / 100;

        for (int i = 1; i <= años; i++) {
            capital = capital + (capital * tasa);
        }

        System.out.printf("Valor futuro: %.2f\n", capital);
        sc.close();
    }
}