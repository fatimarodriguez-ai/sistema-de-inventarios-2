import java.util.Scanner;

public final class Generadortablas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un numero: ");
        int numero = scanner.nextInt();
        int contador = 7;

        //20 filas
        for (int a = 0; a < 20; a++) {

        //10 columnas
        for (int b = 0; b < 10; b++) {

        // Fórmula para saber qué múltiplo va aquí
            int posicion = a * 10 + b + 1;
            int multiplo = numero * posicion;

        // Imprimir el número (con espacio para alinear)
            System.out.print(multiplo + "\t"); // \t es tabulación
        }

        System.out.println();

        }
    }
}