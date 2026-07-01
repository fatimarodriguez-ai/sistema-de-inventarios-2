import java.util.Scanner;
public class Multiplos {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = leer.nextInt();

        System.out.println("\nTabla de múltiplos de " + numero);
        System.out.println("----------------------------------------");

        // Hacer 20 filas
        for (int fila = 1; fila <= 20; fila++) {

            // En cada fila, imprimir 10 números
            for (int columna = 1; columna <= 10; columna++) {
                // Calcular el múltiplo: número × ((fila-1)×10 + columna)
                int multiplo = numero * ((fila - 1) * 10 + columna);
                System.out.print(multiplo + " ");
            }
            System.out.println();
        }
        leer.close();
    }
}