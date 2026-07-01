import java.util.Scanner;
public class SumaNumeros {
    public static void main(String [] args){
        Scanner scanner = new Scanner(System.in);

        double quetzales1 = 5.10;
        double  quetzales2 = 3.2;
        double suma = quetzales1 + quetzales2;
        char respuesta = 's';

        while (respuesta == 's') {
            System.out.println("La suma de numero " + suma);
            System.out.println("Quiere sumar otra vez? (s = si, n = no): ");
            respuesta = scanner.next().charAt(0);

        }
    }
}