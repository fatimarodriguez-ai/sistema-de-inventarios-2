import java.util.Scanner;
public class AnalisisTiempo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Capital: ");
        double cap = sc.nextDouble();

        System.out.print("Tasa (%): ");
        double tasa = sc.nextDouble() / 100;

        System.out.print("Objetivo: ");
        double obj = sc.nextDouble();

        int años = 0;

        while (cap < obj) {
            cap = cap + (cap * tasa);
            años++;
        }

        System.out.println("Años: " + años);
    }
}