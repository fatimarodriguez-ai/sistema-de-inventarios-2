public class Piramide {
    public static void main(String[] args) {
        int altura = 20;

        for (int fila = 1; fila <= altura; fila++) {
            // Bucle 1: espacios en blanco
            for (int espacio = 1; espacio <= altura - fila; espacio++) {
                System.out.print(" ");
            }

            // Bucle 2: caracteres "X"
            for (int x = 1; x <= (fila * 2 - 1); x++) {
                System.out.print("X");
            }

            // Salto de línea después de cada fila
            System.out.println();
        }
    }
}