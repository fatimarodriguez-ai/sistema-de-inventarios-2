import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char cont = 's';
        while (cont == 's' || cont == 'S') {
            System.out.print("Operación: ");
            double a = sc.nextDouble();
            char op = sc.next().charAt(0);
            double b = sc.nextDouble();
            double r = 0;
            switch (op) {
                case '+': r = a + b; break;
                case '-': r = a - b; break;
                case '*': r = a * b; break;
                case '/': r = (b != 0) ? a / b : 0;
                    if (b == 0) System.out.println("Error: /0");
                    break;
                default: System.out.println("Operador inválido");
            }
            if (op == '+' || op == '-' || op == '*' || (op == '/' && b != 0))
                System.out.println("= " + r);
            System.out.print("¿Continuar? (s/n): ");
            cont = sc.next().charAt(0);
        }
        System.out.println("Fin");
        sc.close();
    }
}